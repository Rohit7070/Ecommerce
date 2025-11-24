package com.example.demo.dto;
import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResponse {
    private Long id;
    private String name;
    private String type;
    private String description;
    private Double price;
    private Integer quantity;
    private Boolean outOfStock;

    private CategoryResponse category;

    private Set<String> tags;

    private List<ProductReviewResponse> reviews;
}
