package vn.ecommerce.laptopshop.domain.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public class CartAddProductRequestDTO {

    @Positive(message = "Product ID phải lớn hơn 0")
    private long productId;

    @Min(value = 1, message = "Số lượng phải lớn hơn hoặc bằng 1")
    private long quantity;

    public long getProductId() {
        return productId;
    }

    public void setProductId(long productId) {
        this.productId = productId;
    }

    public long getQuantity() {
        return quantity;
    }

    public void setQuantity(long quantity) {
        this.quantity = quantity;
    }
}
