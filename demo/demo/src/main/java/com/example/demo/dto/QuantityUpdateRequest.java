package com.example.demo.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuantityUpdateRequest {
    private Operation op; // INCREASE or DECREASE

    private Integer amount;

    public enum Operation {
        INCREASE, DECREASE
    }
}
