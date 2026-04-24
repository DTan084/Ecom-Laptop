package vn.ecommerce.laptopshop.controller.client;

import java.util.Collections;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.Product;
import vn.ecommerce.laptopshop.domain.Product_;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;
import vn.ecommerce.laptopshop.domain.dto.CartReadDTO;
import vn.ecommerce.laptopshop.domain.dto.CartUpdateDTO;
import vn.ecommerce.laptopshop.domain.dto.ProductCriteriaDTO;
import vn.ecommerce.laptopshop.domain.dto.ProductReadDTO;
import vn.ecommerce.laptopshop.exception.ResourceNotFoundException;
import vn.ecommerce.laptopshop.mapper.CartMapper;
import vn.ecommerce.laptopshop.mapper.ProductMapper;
import vn.ecommerce.laptopshop.service.ICartService;
import vn.ecommerce.laptopshop.service.ICheckoutService;
import vn.ecommerce.laptopshop.service.IProductService;
import vn.ecommerce.laptopshop.service.IUserService;
import vn.ecommerce.laptopshop.util.AuthenticationHelper;
import vn.ecommerce.laptopshop.util.PaginationUtils;

@Controller
public class ItemController {

    private final IProductService productService;
    private final ICartService cartService;
    private final ICheckoutService checkoutService;
    private final IUserService userService;
    private final CartMapper cartMapper;
    private final ProductMapper productMapper;
    private final AuthenticationHelper authHelper;

    public ItemController(IProductService productService, ICartService cartService, ICheckoutService checkoutService,
            IUserService userService, CartMapper cartMapper, ProductMapper productMapper, AuthenticationHelper authHelper) {
        this.productService = productService;
        this.cartService = cartService;
        this.checkoutService = checkoutService;
        this.userService = userService;
        this.cartMapper = cartMapper;
        this.productMapper = productMapper;
        this.authHelper = authHelper;
    }

    @GetMapping("/product/{id}")
    public String getProductPage(Model model, @PathVariable long id) {
        ProductReadDTO product = this.productMapper.toReadDTO(
                this.productService.fetchProductById(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id = " + id)));
        model.addAttribute("product", product);
        model.addAttribute("id", id);
        return "client/product/detail";
    }

    @PostMapping("/add-product-to-cart/{id}")
    public String addProductToCart(@PathVariable long id, HttpServletRequest request) {
        String email = this.authHelper.getCurrentUserEmail();
        if (email == null) {
            return "redirect:/login";
        }

        HttpSession session = request.getSession(false);
        this.cartService.handleAddProductToCart(email, id, session, 1);
        return "redirect:/";
    }

    @GetMapping("/cart")
    public String getCartPage(Model model, HttpServletRequest request) {
        User currentUser = this.authHelper.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        Cart cart = this.cartService.fetchByUser(currentUser);
        CartReadDTO cartReadDTO = this.cartMapper.toReadDTO(cart);
        CartUpdateDTO cartUpdateDTO = this.cartMapper.toUpdateDTO(cart);

        model.addAttribute("cartDetails", cartReadDTO.getCartDetails());
        model.addAttribute("totalPrice", cartReadDTO.getTotalPrice());
        model.addAttribute("cart", cartReadDTO);
        model.addAttribute("cartUpdate", cartUpdateDTO);

        return "client/cart/show";
    }

    @PostMapping("/delete-cart-product/{id}")
    public String deleteCartDetail(@PathVariable long id, HttpServletRequest request) {
        if (!this.authHelper.isAuthenticated()) {
            return "redirect:/login";
        }

        HttpSession session = request.getSession(false);
        this.cartService.handleRemoveCartDetail(id, session);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String getCheckOutPage(Model model, HttpServletRequest request) {
        User currentUser = this.authHelper.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        Cart cart = this.cartService.fetchByUser(currentUser);
        CartReadDTO cartReadDTO = this.cartMapper.toReadDTO(cart);

        model.addAttribute("cartDetails", cartReadDTO.getCartDetails());
        model.addAttribute("totalPrice", cartReadDTO.getTotalPrice());

        return "client/cart/checkout";
    }

    @PostMapping("/confirm-checkout")
    public String getCheckOutPage(@ModelAttribute("cartUpdate") CartUpdateDTO cartUpdate) {
        this.checkoutService.handleUpdateCartBeforeCheckout(
                cartUpdate == null ? Collections.emptyList() : cartUpdate.getCartDetails());
        return "redirect:/checkout";
    }

    @PostMapping("/place-order")
    public String handlePlaceOrder(
            HttpServletRequest request,
            @RequestParam("receiverName") String receiverName,
            @RequestParam("receiverAddress") String receiverAddress,
            @RequestParam("receiverPhone") String receiverPhone) {
        User currentUser = this.authHelper.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        HttpSession session = request.getSession(false);
        this.checkoutService.handlePlaceOrder(currentUser, session, receiverName, receiverAddress, receiverPhone);

        return "redirect:/thanks";
    }

    @GetMapping("/thanks")
    public String getThankYouPage(Model model) {

        return "client/cart/thanks";
    }

    @PostMapping("/add-product-from-view-detail")
    public String handleAddProductFromViewDetail(
            @RequestParam("id") long id,
            @RequestParam("quantity") long quantity,
            HttpServletRequest request) {
        String email = this.authHelper.getCurrentUserEmail();
        if (email == null) {
            return "redirect:/login";
        }

        HttpSession session = request.getSession(false);
        this.cartService.handleAddProductToCart(email, id, session, quantity);
        return "redirect:/product/" + id;
    }

    @GetMapping("/products")
    public String getProductPage(Model model,
            ProductCriteriaDTO productCriteriaDTO,
            HttpServletRequest request) {
        int page = PaginationUtils.parsePage(
                productCriteriaDTO != null && productCriteriaDTO.getPage() != null
                        && productCriteriaDTO.getPage().isPresent()
                                ? productCriteriaDTO.getPage().get()
                                : null);

        Pageable pageable = PageRequest.of(page - 1, PaginationConstants.CLIENT_PAGE_SIZE);

        if (productCriteriaDTO != null && productCriteriaDTO.getSort() != null
                && productCriteriaDTO.getSort().isPresent()) {
            String sort = productCriteriaDTO.getSort().get();
            if (sort.equals("gia-tang-dan")) {
                pageable = PageRequest.of(page - 1, PaginationConstants.CLIENT_PAGE_SIZE,
                        Sort.by(Product_.PRICE).ascending());
            } else if (sort.equals("gia-giam-dan")) {
                pageable = PageRequest.of(page - 1, PaginationConstants.CLIENT_PAGE_SIZE,
                        Sort.by(Product_.PRICE).descending());
            }
        }

        Page<Product> prs = this.productService.fetchProductsWithSpec(pageable, productCriteriaDTO);
        List<ProductReadDTO> products = prs.getContent().isEmpty()
                ? Collections.emptyList()
                : this.productMapper.toReadDTOList(prs.getContent());

        String qs = PaginationUtils.removePageParam(request.getQueryString(), page);

        model.addAttribute("products", products);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", prs.getTotalPages());
        model.addAttribute("queryString", qs);
        return "client/product/show";
    }

}

