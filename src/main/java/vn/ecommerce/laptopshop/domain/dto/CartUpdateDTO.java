package vn.ecommerce.laptopshop.domain.dto;

import java.util.ArrayList;
import java.util.List;

public class CartUpdateDTO {
    private List<CartDetailUpdateDTO> cartDetails = new ArrayList<>();

    public List<CartDetailUpdateDTO> getCartDetails() {
        return cartDetails;
    }

    public void setCartDetails(List<CartDetailUpdateDTO> cartDetails) {
        this.cartDetails = cartDetails;
    }
}
