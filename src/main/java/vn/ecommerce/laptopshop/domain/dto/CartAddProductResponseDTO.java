package vn.ecommerce.laptopshop.domain.dto;

public class CartAddProductResponseDTO {

    private int cartSum;
    private String message;

    public CartAddProductResponseDTO() {
    }

    public CartAddProductResponseDTO(int cartSum, String message) {
        this.cartSum = cartSum;
        this.message = message;
    }

    public int getCartSum() {
        return cartSum;
    }

    public void setCartSum(int cartSum) {
        this.cartSum = cartSum;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
