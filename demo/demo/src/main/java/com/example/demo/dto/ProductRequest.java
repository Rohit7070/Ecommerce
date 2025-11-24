package com.example.demo.dto;

import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {
    private String name;

    private String type;

    private String description;

    private Double price;

    private Integer quantity;

    private Long categoryId;

    Set<Long> tagIds;
}
