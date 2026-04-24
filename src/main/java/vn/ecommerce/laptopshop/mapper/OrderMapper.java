package vn.ecommerce.laptopshop.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.OrderDetail;
import vn.ecommerce.laptopshop.domain.dto.OrderDetailReadDTO;
import vn.ecommerce.laptopshop.domain.dto.OrderReadDTO;
import vn.ecommerce.laptopshop.domain.dto.OrderUpdateDTO;

@Component
public class OrderMapper {

    public OrderReadDTO toReadDTO(Order order) {
        OrderReadDTO dto = new OrderReadDTO();
        dto.setId(order.getId());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setReceiverName(order.getReceiverName());
        dto.setReceiverAddress(order.getReceiverAddress());
        dto.setReceiverPhone(order.getReceiverPhone());
        dto.setStatus(order.getStatus());
        if (order.getUser() != null) {
            dto.setUserId(order.getUser().getId());
            dto.setUserFullName(order.getUser().getFullName());
        }
        dto.setOrderDetails(toDetailReadDTOList(order.getOrderDetails()));
        return dto;
    }

    public OrderUpdateDTO toUpdateDTO(Order order) {
        OrderUpdateDTO dto = new OrderUpdateDTO();
        dto.setId(order.getId());
        dto.setStatus(order.getStatus());
        return dto;
    }

    public OrderDetailReadDTO toDetailReadDTO(OrderDetail orderDetail) {
        OrderDetailReadDTO dto = new OrderDetailReadDTO();
        dto.setId(orderDetail.getId());
        dto.setPrice(orderDetail.getPrice());
        dto.setQuantity(orderDetail.getQuantity());
        if (orderDetail.getProduct() != null) {
            dto.setProductId(orderDetail.getProduct().getId());
            dto.setProductName(orderDetail.getProduct().getName());
            dto.setProductImage(orderDetail.getProduct().getImage());
        }
        return dto;
    }

    public List<OrderReadDTO> toReadDTOList(List<Order> orders) {
        if (orders == null) {
            return Collections.emptyList();
        }
        return orders.stream().map(this::toReadDTO).collect(Collectors.toList());
    }

    public List<OrderDetailReadDTO> toDetailReadDTOList(List<OrderDetail> orderDetails) {
        if (orderDetails == null) {
            return Collections.emptyList();
        }
        return orderDetails.stream().map(this::toDetailReadDTO).collect(Collectors.toList());
    }
}
