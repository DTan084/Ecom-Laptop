package vn.ecommerce.laptopshop.controller.client;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import vn.ecommerce.laptopshop.domain.Order;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;
import vn.ecommerce.laptopshop.domain.dto.OrderReadDTO;
import vn.ecommerce.laptopshop.domain.dto.ProductReadDTO;
import vn.ecommerce.laptopshop.domain.dto.RegisterDTO;
import vn.ecommerce.laptopshop.mapper.OrderMapper;
import vn.ecommerce.laptopshop.mapper.ProductMapper;
import vn.ecommerce.laptopshop.service.IOrderService;
import vn.ecommerce.laptopshop.service.IProductService;
import vn.ecommerce.laptopshop.service.IUserRegistrationService;
import vn.ecommerce.laptopshop.service.IUserService;
import vn.ecommerce.laptopshop.util.AuthenticationHelper;

@Controller
public class HomePageController {

    private final IProductService productService;
    private final IUserService userService;
    private final IOrderService orderService;
    private final IUserRegistrationService userRegistrationService;
    private final OrderMapper orderMapper;
    private final ProductMapper productMapper;
    private final AuthenticationHelper authHelper;

    public HomePageController(
            IProductService productService,
            IUserService userService,
            IOrderService orderService,
            IUserRegistrationService userRegistrationService,
            OrderMapper orderMapper,
            ProductMapper productMapper,
            AuthenticationHelper authHelper) {
        this.productService = productService;
        this.userService = userService;
        this.orderService = orderService;
        this.userRegistrationService = userRegistrationService;
        this.orderMapper = orderMapper;
        this.productMapper = productMapper;
        this.authHelper = authHelper;
    }

    @GetMapping("/")
    public String getHomePage(Model model) {
        Pageable pageable = PageRequest.of(0, PaginationConstants.CLIENT_PAGE_SIZE);
        List<ProductReadDTO> products = this.productMapper.toReadDTOList(
                this.productService.fetchProducts(pageable).getContent());
        model.addAttribute("products", products);
        return "client/homepage/show";
    }

    @GetMapping("/register")
    public String getRegisterPage(Model model) {
        model.addAttribute("registerUser", new RegisterDTO());
        return "client/auth/register";
    }

    @PostMapping("/register")
    public String handleRegister(
            @ModelAttribute("registerUser") @Valid RegisterDTO registerDTO,
            BindingResult bindingResult) {

        // validate
        if (bindingResult.hasErrors()) {
            return "client/auth/register";
        }

        this.userRegistrationService.registerCustomer(registerDTO);
        return "redirect:/login";

    }

    @GetMapping("/login")
    public String getLoginPage(Model model) {

        return "client/auth/login";
    }

    @GetMapping("/access-deny")
    public String getDenyPage(Model model) {

        return "client/auth/deny";
    }

    @GetMapping("/order-history")
    public String getOrderHistoryPage(Model model, HttpServletRequest request) {
        User currentUser = this.authHelper.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<Order> orders = this.orderService.fetchOrderByUser(currentUser);
        List<OrderReadDTO> orderReadDTOs = this.orderMapper.toReadDTOList(orders);
        model.addAttribute("orders", orderReadDTOs);

        return "client/cart/order-history";
    }

}

