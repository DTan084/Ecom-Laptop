package vn.ecommerce.laptopshop.service;

import org.springframework.stereotype.Service;

import vn.ecommerce.laptopshop.repository.OrderRepository;
import vn.ecommerce.laptopshop.repository.ProductRepository;
import vn.ecommerce.laptopshop.repository.UserRepository;

@Service
public class DashboardService implements IDashboardService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public DashboardService(
            UserRepository userRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    public long countUsers() {
        return this.userRepository.count();
    }

    @Override
    public long countProducts() {
        return this.productRepository.count();
    }

    @Override
    public long countOrders() {
        return this.orderRepository.count();
    }
}