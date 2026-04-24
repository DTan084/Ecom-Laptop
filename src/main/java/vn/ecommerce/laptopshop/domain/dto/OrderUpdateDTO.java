package vn.ecommerce.laptopshop.domain.dto;

import jakarta.validation.constraints.NotBlank;

public class OrderUpdateDTO {
    private long id;

    @NotBlank(message = "Status không được để trống")
    private String status;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
