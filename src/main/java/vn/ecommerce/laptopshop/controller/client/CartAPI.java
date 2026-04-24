package vn.ecommerce.laptopshop.controller.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import vn.ecommerce.laptopshop.domain.constant.SessionAttributeConstants;
import vn.ecommerce.laptopshop.domain.dto.CartAddProductRequestDTO;
import vn.ecommerce.laptopshop.domain.dto.CartAddProductResponseDTO;
import vn.ecommerce.laptopshop.service.ICartService;

@RestController
public class CartAPI {

    private final ICartService cartService;

    public CartAPI(ICartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/api/add-product-to-cart")
    public ResponseEntity<CartAddProductResponseDTO> addProductToCart(
            @RequestBody @Valid CartAddProductRequestDTO request,
            HttpServletRequest httpRequest) {
        if (request == null || request.getProductId() <= 0) {
            return ResponseEntity.badRequest().build();
        }

        HttpSession session = httpRequest.getSession(false);
        if (session == null || session.getAttribute(SessionAttributeConstants.EMAIL) == null) {
            return ResponseEntity.status(401).build();
        }

        String email = (String) session.getAttribute(SessionAttributeConstants.EMAIL);
        long quantity = Math.max(1, request.getQuantity());
        this.cartService.handleAddProductToCart(email, request.getProductId(), session, quantity);

        Object sumObject = session.getAttribute(SessionAttributeConstants.CART_SUM);
        int sum = sumObject instanceof Integer ? (Integer) sumObject : 0;

        CartAddProductResponseDTO response = new CartAddProductResponseDTO(sum, "Đã thêm sản phẩm vào giỏ hàng");
        return ResponseEntity.ok().body(response);
    }

}
