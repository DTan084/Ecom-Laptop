package vn.ecommerce.laptopshop.service;

import jakarta.servlet.http.HttpSession;
import vn.ecommerce.laptopshop.domain.Cart;
import vn.ecommerce.laptopshop.domain.User;

public interface ICartService {
    void handleAddProductToCart(String email, long productId, HttpSession session, long quantity);

    Cart fetchByUser(User user);

    void handleRemoveCartDetail(long cartDetailId, HttpSession session);
}
