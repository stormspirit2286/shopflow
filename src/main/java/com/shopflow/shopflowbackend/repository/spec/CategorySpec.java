package com.shopflow.shopflowbackend.repository.spec;

import com.shopflow.shopflowbackend.entity.Category;
import org.springframework.data.jpa.domain.Specification;

public class CategorySpec {

    private CategorySpec() {}

    public static Specification<Category> hasName(String name) {
        return (root, query, cb) ->
                name == null || name.isBlank()
                        ? cb.conjunction()
                        : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }
}
