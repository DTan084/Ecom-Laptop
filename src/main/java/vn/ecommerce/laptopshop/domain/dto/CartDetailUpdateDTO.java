package vn.ecommerce.laptopshop.domain.dto;

public class CartDetailUpdateDTO {
    private long id;
    private long quantity;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }
}
