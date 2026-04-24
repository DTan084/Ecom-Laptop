package vn.ecommerce.laptopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.OrderUpdateDTO;

public interface IOrderService {
    Page<Order> fetchAllOrders(Pageable page);

    Optional<Order> fetchOrderById(long id);

    void deleteOrderById(long id);

    void updateOrder(OrderUpdateDTO orderUpdateDTO);

    List<Order> fetchOrderByUser(User user);
}
