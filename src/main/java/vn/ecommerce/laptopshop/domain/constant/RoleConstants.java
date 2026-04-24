package vn.ecommerce.laptopshop.domain.constant;

public final class RoleConstants {
    public static final String ROLE_PREFIX = "ROLE_";
    public static final String USER = "USER";
    public static final String ADMIN = "ADMIN";

    private RoleConstants() {
    }

    public static String toAuthority(String roleName) {
        return ROLE_PREFIX + roleName;
    }
}
