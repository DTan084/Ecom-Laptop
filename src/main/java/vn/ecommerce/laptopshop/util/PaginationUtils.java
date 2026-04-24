package vn.ecommerce.laptopshop.util;

import vn.ecommerce.laptopshop.domain.constant.PaginationConstants;

public final class PaginationUtils {

    private PaginationUtils() {
    }

    /**
     * Parse page number from an optional string, defaulting to 1.
     */
    public static int parsePage(String pageParam) {
        if (pageParam == null || pageParam.isBlank()) {
            return PaginationConstants.DEFAULT_PAGE;
        }
        return Integer.parseInt(pageParam);
    }

    /**
     * Remove the "page=N" segment from a query string so pagination links stay clean.
     */
    public static String removePageParam(String queryString, int page) {
        if (queryString == null || queryString.isBlank()) {
            return "";
        }
        return queryString.replace("page=" + page, "");
    }
}
