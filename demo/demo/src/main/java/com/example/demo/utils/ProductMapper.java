package com.example.demo.utils;

import com.example.demo.dto.*;
import com.example.demo.entities.Product;
import com.example.demo.entities.Tag;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class ProductMapper {

    public static ProductResponse toResponse(Product p) {

        Set<String> tagNames = (p.getTags() == null)
                ? Set.of()
                : p.getTags().stream().map(Tag::getName).collect(Collectors.toSet());

        return ProductResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .type(p.getType())
                .description(p.getDescription())
                .price(p.getPrice())
                .quantity(p.getQuantity())
                .outOfStock(p.getOutOfStock())
                .category(CategoryMapper.toResponse(p.getCategory()))
                .tags(tagNames)
                .reviews(Collections.emptyList()) // adjust later
                .build();
    }

    public static Product toEntity(ProductRequest req) {

        Product product = Product.builder()
                .name(req.getName())
                .type(req.getType())
                .description(req.getDescription())
                .price(req.getPrice())
                .quantity(req.getQuantity())
                .build();

        product.setTags(new HashSet<>()); // ✅ IMPORTANT
        return product;
    }

    public static void updateEntityFromRequest(Product p, ProductRequest req) {
        p.setName(req.getName());
        p.setType(req.getType());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setQuantity(req.getQuantity());
    }
}
