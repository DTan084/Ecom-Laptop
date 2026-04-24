package vn.ecommerce.laptopshop.domain.dto;

import java.util.ArrayList;
import java.util.List;

public class CartReadDTO {
    private long id;
    private int sum;
    private double totalPrice;
    private List<CartDetailReadDTO> cartDetails = new ArrayList<>();

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public List<CartDetailReadDTO> getCartDetails() {
        return cartDetails;
    }

    public void setCartDetails(List<CartDetailReadDTO> cartDetails) {
        this.cartDetails = cartDetails;
    }
}
