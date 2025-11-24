package com.example.demo.utils;

import com.example.demo.dto.ProductReviewResponse;
import com.example.demo.entities.ProductReview;

public class ProductReviewMapper {
    public static ProductReviewResponse toResponse(ProductReview r) {
        return ProductReviewResponse.builder()
                .id(r.getId())
                .customerName(r.getCustomerName())
                .rating(r.getRating())
                .comment(r.getComment())
                .createdAt(r.getCreatedAt())
                .build();
    }
}
