package com.shopflow.shopflowbackend.repository.spec;

import com.shopflow.shopflowbackend.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.UUID;

public class ProductSpecification {
    private ProductSpecification() {}

    public static Specification<Product> hasName(String name) {
        return (root, query, cb) ->
                name == null || name.isBlank()
                        ? cb.conjunction()
                        : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Product> hasCategoryId(UUID categoryId) {
        return (root, query, cb) ->
                categoryId == null ? cb.conjunction() :  cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Product> hasPriceBetween(BigDecimal priceMin, BigDecimal priceMax) {
        return (root, query, cb) -> {
            if (priceMin != null && priceMax != null) {
                if (priceMin.compareTo(priceMax) > 0) {
                    return cb.conjunction();
                }
                return cb.between(root.get("price"), priceMin,  priceMax);
            }
            if (priceMax != null) {
                return cb.lessThanOrEqualTo(root.get("price"), priceMax);
            }

            if (priceMin != null) {
                return cb.greaterThanOrEqualTo(root.get("price"), priceMin);
            }
            return cb.conjunction();
        };
    }

    public static Specification<Product> hasIsActive(boolean isActive) {
        return (root, query, cb) ->
                cb.equal(root.get("isActive"), isActive);
    }
}
