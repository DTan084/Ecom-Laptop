package vn.ecommerce.laptopshop.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.servlet.http.HttpSession;
import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.CartDetail;
import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.SessionAttributeConstants;
import vn.ecommerce.laptopshop.repository.CartDetailRepository;
import vn.ecommerce.laptopshop.repository.CartRepository;
import vn.ecommerce.laptopshop.repository.ProductRepository;

@Service
public class CartService implements ICartService {

    private final ProductRepository productRepository;
    private final CartRepository cartRepository;
    private final CartDetailRepository cartDetailRepository;
    private final IUserService userService;

    public CartService(
            ProductRepository productRepository,
            CartRepository cartRepository,
            CartDetailRepository cartDetailRepository,
            IUserService userService) {
        this.productRepository = productRepository;
        this.cartRepository = cartRepository;
        this.cartDetailRepository = cartDetailRepository;
        this.userService = userService;
    }

    @Override
    @Transactional
    public void handleAddProductToCart(String email, long productId, HttpSession session, long quantity) {
        if (session == null) {
            return;
        }

        User user = this.userService.getUserByEmail(email);
        if (user == null) {
            return;
        }

        long normalizedQuantity = Math.max(1, quantity);
        Cart cart = this.cartRepository.findByUser(user);

        if (cart == null) {
            Cart otherCart = new Cart();
            otherCart.setUser(user);
            otherCart.setSum(0);

            cart = this.cartRepository.save(otherCart);
        }

        Optional<Product> productOptional = this.productRepository.findById(productId);
        if (productOptional.isEmpty()) {
            return;
        }

        Product realProduct = productOptional.get();
        CartDetail oldDetail = this.cartDetailRepository.findByCartAndProduct(cart, realProduct);
        if (oldDetail == null) {
            CartDetail cd = new CartDetail();
            cd.setCart(cart);
            cd.setProduct(realProduct);
            cd.setPrice(realProduct.getPrice());
            cd.setQuantity(normalizedQuantity);
            this.cartDetailRepository.save(cd);

            int s = cart.getSum() + 1;
            cart.setSum(s);
            this.cartRepository.save(cart);
            session.setAttribute(SessionAttributeConstants.CART_SUM, s);
        } else {
            oldDetail.setQuantity(oldDetail.getQuantity() + normalizedQuantity);
            this.cartDetailRepository.save(oldDetail);
            session.setAttribute(SessionAttributeConstants.CART_SUM, cart.getSum());
        }
    }

    @Override
    public Cart fetchByUser(User user) {
        return this.cartRepository.findByUser(user);
    }

    @Override
    @Transactional
    public void handleRemoveCartDetail(long cartDetailId, HttpSession session) {
        if (session == null) {
            return;
        }

        Optional<CartDetail> cartDetailOptional = this.cartDetailRepository.findById(cartDetailId);
        if (cartDetailOptional.isPresent()) {
            CartDetail cartDetail = cartDetailOptional.get();

            Cart currentCart = cartDetail.getCart();
            this.cartDetailRepository.deleteById(cartDetailId);

            if (currentCart.getSum() > 1) {
                int s = currentCart.getSum() - 1;
                currentCart.setSum(s);
                session.setAttribute(SessionAttributeConstants.CART_SUM, s);
                this.cartRepository.save(currentCart);
            } else {
                this.cartRepository.deleteById(currentCart.getId());
                session.setAttribute(SessionAttributeConstants.CART_SUM, 0);
            }
        }
    }
}
