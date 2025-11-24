package com.example.demo.utils;

import com.example.demo.entities.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> hasType(String type) {
        return (root, query, cb) -> {
            if (type == null || type.isEmpty()) return null;
            return cb.equal(root.get("type"), type);
        };
    }

    public static Specification<Product> hasOutOfStock(Boolean outOfStock) {
        return (root, query, cb) -> {
            if (outOfStock == null) return null;
            return cb.equal(root.get("outOfStock"), outOfStock);
        };
    }

    public static Specification<Product> filterBy(String type, Boolean outOfStock) {
        return Specification.allOf(
                hasType(type),
                hasOutOfStock(outOfStock)
        );
    }
}

