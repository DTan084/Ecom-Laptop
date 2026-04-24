package vn.ecommerce.laptopshop.domain.constant;

import java.util.Arrays;
import java.util.Optional;

public enum PriceRange {
    UNDER_10M("duoi-10-trieu", 1, 10_000_000),
    FROM_10_TO_15M("10-15-trieu", 10_000_000, 15_000_000),
    FROM_15_TO_20M("15-20-trieu", 15_000_000, 20_000_000),
    OVER_20M("tren-20-trieu", 20_000_000, 200_000_000);

    private final String slug;
    private final double min;
    private final double max;

    PriceRange(String slug, double min, double max) {
        this.slug = slug;
        this.min = min;
        this.max = max;
    }

    public String getSlug() {
        return slug;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public static Optional<PriceRange> fromSlug(String slug) {
        return Arrays.stream(values())
                .filter(range -> range.slug.equals(slug))
                .findFirst();
    }
}
