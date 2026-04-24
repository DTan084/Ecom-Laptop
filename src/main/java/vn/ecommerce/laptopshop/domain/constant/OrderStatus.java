package vn.ecommerce.laptopshop.domain.constant;

public enum OrderStatus {
    PENDING("PENDING"),
    SHIPPING("SHIPPING"),
    COMPLETED("COMPLETED"),
    CANCELED("CANCELED");

    private final String value;

    OrderStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
