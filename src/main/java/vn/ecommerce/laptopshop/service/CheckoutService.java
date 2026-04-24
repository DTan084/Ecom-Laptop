package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.servlet.http.HttpSession;
import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.CartDetail;
import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.OrderDetail;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.OrderStatus;
import vn.ecommerce.laptopshop.domain.dto.CartDetailUpdateDTO;
import vn.ecommerce.laptopshop.repository.CartDetailRepository;
import vn.ecommerce.laptopshop.repository.CartRepository;
import vn.ecommerce.laptopshop.repository.OrderDetailRepository;
import vn.ecommerce.laptopshop.repository.OrderRepository;

@Service
public class CheckoutService implements ICheckoutService {

    private final CartRepository cartRepository;
    private final CartDetailRepository cartDetailRepository;
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public CheckoutService(
            CartRepository cartRepository,
            CartDetailRepository cartDetailRepository,
            OrderRepository orderRepository,
            OrderDetailRepository orderDetailRepository) {
        this.cartRepository = cartRepository;
        this.cartDetailRepository = cartDetailRepository;
        this.orderRepository = orderRepository;
        this.orderDetailRepository = orderDetailRepository;
    }

    @Override
    @Transactional
    public void handleUpdateCartBeforeCheckout(List<CartDetailUpdateDTO> cartDetails) {
        if (cartDetails == null || cartDetails.isEmpty()) {
            return;
        }

        for (CartDetailUpdateDTO cartDetail : cartDetails) {
            Optional<CartDetail> cdOptional = this.cartDetailRepository.findById(cartDetail.getId());
            if (cdOptional.isPresent()) {
                CartDetail currentCartDetail = cdOptional.get();
                currentCartDetail.setQuantity(Math.max(1, cartDetail.getQuantity()));
                this.cartDetailRepository.save(currentCartDetail);
            }
        }
    }

    @Override
    @Transactional
    public void handlePlaceOrder(
            User user, HttpSession session,
            String receiverName, String receiverAddress, String receiverPhone) {
        if (user == null || session == null) {
            return;
        }

        Cart cart = this.cartRepository.findByUser(user);
        if (cart != null) {
            List<CartDetail> cartDetails = cart.getCartDetails();

            if (cartDetails != null && !cartDetails.isEmpty()) {

                Order order = new Order();
                order.setUser(user);
                order.setReceiverName(receiverName);
                order.setReceiverAddress(receiverAddress);
                order.setReceiverPhone(receiverPhone);
                order.setStatus(OrderStatus.PENDING.getValue());

                double sum = 0;
                for (CartDetail cd : cartDetails) {
                    long quantity = Math.max(1, cd.getQuantity());
                    sum += cd.getPrice() * quantity;
                }
                order.setTotalPrice(sum);
                order = this.orderRepository.save(order);

                for (CartDetail cd : cartDetails) {
                    long quantity = Math.max(1, cd.getQuantity());
                    OrderDetail orderDetail = new OrderDetail();
                    orderDetail.setOrder(order);
                    orderDetail.setProduct(cd.getProduct());
                    orderDetail.setPrice(cd.getPrice());
                    orderDetail.setQuantity(quantity);

                    this.orderDetailRepository.save(orderDetail);
                }

                for (CartDetail cd : cartDetails) {
                    this.cartDetailRepository.deleteById(cd.getId());
                }

                this.cartRepository.deleteById(cart.getId());
                session.setAttribute("sum", 0);
            }
        }

    }
}
