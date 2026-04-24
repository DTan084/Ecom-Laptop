package vn.ecommerce.laptopshop.service;

import java.util.List;

import jakarta.servlet.http.HttpSession;
import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.domain.dto.CartDetailUpdateDTO;

public interface ICheckoutService {
    void handleUpdateCartBeforeCheckout(List<CartDetailUpdateDTO> cartDetails);

    void handlePlaceOrder(
            User user,
            HttpSession session,
            String receiverName,
            String receiverAddress,
            String receiverPhone);
}
