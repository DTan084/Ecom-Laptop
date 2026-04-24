package vn.ecommerce.laptopshop.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import vn.ecommerce.laptopshop.domain.User;
import vn.ecommerce.laptopshop.service.IUserService;

@Component
public class AuthenticationHelper {

    private final IUserService userService;

    public AuthenticationHelper(IUserService userService) {
        this.userService = userService;
    }

    /**
     * Get current authenticated user from Spring Security context.
     * Returns null if user is not authenticated.
     */
    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() 
                || "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }

        String email = authentication.getName();
        return this.userService.getUserByEmail(email);
    }

    /**
     * Get current authenticated user's email.
     * Returns null if user is not authenticated.
     */
    public String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()
                || "anonymousUser".equals(authentication.getPrincipal())) {
            return null;
        }
        return authentication.getName();
    }

    /**
     * Check if current user is authenticated.
     */
    public boolean isAuthenticated() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getPrincipal());
    }
}
