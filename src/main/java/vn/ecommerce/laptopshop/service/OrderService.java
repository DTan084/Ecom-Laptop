package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.OrderDetail;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.OrderUpdateDTO;
import vn.ecommerce.laptopshop.repository.OrderDetailRepository;
import vn.ecommerce.laptopshop.repository.OrderRepository;

@Service
public class OrderService implements IOrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public OrderService(
            OrderRepository orderRepository,
            OrderDetailRepository orderDetailRepository) {
        this.orderDetailRepository = orderDetailRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public Page<Order> fetchAllOrders(Pageable page) {
        return this.orderRepository.findAll(page);
    }

    @Override
    public Optional<Order> fetchOrderById(long id) {
        return this.orderRepository.findById(id);
    }

    @Override
    @Transactional
    public void deleteOrderById(long id) {
        // delete order detail
        Optional<Order> orderOptional = this.fetchOrderById(id);
        if (orderOptional.isPresent()) {
            Order order = orderOptional.get();
            List<OrderDetail> orderDetails = order.getOrderDetails();
            for (OrderDetail orderDetail : orderDetails) {
                this.orderDetailRepository.deleteById(orderDetail.getId());
            }
        }

        this.orderRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void updateOrder(OrderUpdateDTO orderUpdateDTO) {
        Optional<Order> orderOptional = this.fetchOrderById(orderUpdateDTO.getId());
        if (orderOptional.isPresent()) {
            Order currentOrder = orderOptional.get();
            currentOrder.setStatus(orderUpdateDTO.getStatus());
            this.orderRepository.save(currentOrder);
        }
    }

    @Override
    public List<Order> fetchOrderByUser(User user) {
        return this.orderRepository.findByUser(user);
    }

}

