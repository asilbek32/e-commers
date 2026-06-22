package uz.ecommerce.mapper;

import org.springframework.data.jpa.domain.Specification;
import uz.ecommerce.entity.ProductEntity;

import java.math.BigDecimal;

public class ProductSpec {

    // Qidiruv — name yoki description ichida
    public static Specification<ProductEntity> hasSearch(String search) {
        return (root, query, cb) -> {
            if (search == null || search.isBlank()) return null;
            String pattern = "%" + search.toLowerCase() + "%";
            return cb.or(
                    cb.like(cb.lower(root.get("name")), pattern),
                    cb.like(cb.lower(root.get("description")), pattern)
            );
        };
    }

    // Kategoriya slug bo'yicha fillter
    public static Specification<ProductEntity> hasCategorySlug(String categorySlug) {
        return (root, query, cb) -> {
            if (categorySlug == null || categorySlug.isBlank()) return null;
            return cb.equal(root.get("category").get("slug"), categorySlug);
        };
    }

    // Brend slug bo'yicha filter
    public static Specification<ProductEntity> hasBrandSlug(String brandSlug) {
        return (root, query, cb) -> {
            if (brandSlug == null || brandSlug.isBlank()) return null;
            return cb.equal(root.get("brand").get("slug"), brandSlug);
        };
    }

    // Minimal narx
    public static Specification<ProductEntity> hasMinPrice(BigDecimal minPrice) {
        return (root, query, cb) -> {
            if (minPrice == null) return null;
            return cb.greaterThanOrEqualTo(root.get("price"), minPrice);
        };
    }

    // Maksimal narx
    public static Specification<ProductEntity> hasMaxPrice(BigDecimal maxPrice) {
        return (root, query, cb) -> {
            if (maxPrice == null) return null;
            return cb.lessThanOrEqualTo(root.get("price"), maxPrice);
        };
    }

    public static Specification<ProductEntity> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("isActive"));
    }

    public static Specification<ProductEntity> isFeatured() {
        return (root, query, cb) -> cb.isTrue(root.get("isFeatured"));
    }
}