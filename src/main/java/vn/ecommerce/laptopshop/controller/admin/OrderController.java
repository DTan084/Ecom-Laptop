package vn.ecommerce.laptopshop.controller.admin;

import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.security.access.annotation.Secured;

import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;
import vn.ecommerce.laptopshop.domain.dto.OrderDeleteDTO;
import vn.ecommerce.laptopshop.domain.dto.OrderReadDTO;
import vn.ecommerce.laptopshop.domain.dto.OrderUpdateDTO;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;
import vn.ecommerce.laptopshop.mapper.OrderMapper;
import vn.ecommerce.laptopshop.service.IOrderService;
import vn.ecommerce.laptopshop.util.PaginationUtils;

@Controller
@Secured("ROLE_ADMIN")
public class OrderController {

    private final IOrderService orderService;
    private final OrderMapper orderMapper;

    public OrderController(IOrderService orderService, OrderMapper orderMapper) {
        this.orderService = orderService;
        this.orderMapper = orderMapper;
    }

    @GetMapping("/admin/order")
    public String getDashboard(Model model,
            @RequestParam(value = "page", required = false) String pageParam) {
        int page = PaginationUtils.parsePage(pageParam);

        Pageable pageable = PageRequest.of(page - 1, PaginationConstants.ADMIN_ORDER_PAGE_SIZE);
        Page<Order> ordersPage = this.orderService.fetchAllOrders(pageable);
        model.addAttribute("orders", ordersPage.getContent().stream()
                .map(this.orderMapper::toReadDTO)
                .collect(Collectors.toList()));
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", ordersPage.getTotalPages());
        return "admin/order/show";
    }

    @GetMapping("/admin/order/{id}")
    public String getOrderDetailPage(Model model, @PathVariable long id) {
        Order order = this.orderService.fetchOrderById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order với id = " + id + " không tồn tại"));
        OrderReadDTO orderReadDTO = this.orderMapper.toReadDTO(order);
        model.addAttribute("order", orderReadDTO);
        model.addAttribute("id", id);
        model.addAttribute("orderDetails", orderReadDTO.getOrderDetails());
        return "admin/order/detail";
    }

    @GetMapping("/admin/order/delete/{id}")
    public String getDeleteOrderPage(Model model, @PathVariable long id) {
        model.addAttribute("id", id);
        OrderDeleteDTO orderDeleteDTO = new OrderDeleteDTO();
        orderDeleteDTO.setId(id);
        model.addAttribute("newOrder", orderDeleteDTO);
        return "admin/order/delete";
    }

    @PostMapping("/admin/order/delete")
    public String postDeleteOrder(@ModelAttribute("newOrder") OrderDeleteDTO order) {
        this.orderService.deleteOrderById(order.getId());
        return "redirect:/admin/order";
    }

    @GetMapping("/admin/order/update/{id}")
    public String getUpdateOrderPage(Model model, @PathVariable long id) {
        Optional<Order> currentOrder = this.orderService.fetchOrderById(id);
        Order order = currentOrder
                .orElseThrow(() -> new ResourceNotFoundException("Order với id = " + id + " không tồn tại"));
        model.addAttribute("newOrder", this.orderMapper.toUpdateDTO(order));
        model.addAttribute("orderView", this.orderMapper.toReadDTO(order));
        return "admin/order/update";
    }

    @PostMapping("/admin/order/update")
    public String handleUpdateOrder(@ModelAttribute("newOrder") OrderUpdateDTO order) {
        this.orderService.updateOrder(order);
        return "redirect:/admin/order";
    }
}

