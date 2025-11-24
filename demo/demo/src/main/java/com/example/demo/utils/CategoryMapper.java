package com.example.demo.utils;

import com.example.demo.dto.CategoryResponse;
import com.example.demo.entities.Category;

public class CategoryMapper {

    public static CategoryResponse toResponse(Category c) {
        if (c == null) return null;

        return CategoryResponse.builder()
                .id(c.getId())
                .name(c.getName())
                .description(c.getDescription())
                .build();
    }
}
