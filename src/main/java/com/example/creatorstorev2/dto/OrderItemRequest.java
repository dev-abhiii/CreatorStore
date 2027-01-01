package com.example.creatorstorev2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemRequest {

    @NotNull(message = "Product id is required")
    private Long productId;

    @Min(value=1, message = "Quantity must be greater than 1")
    @NotNull(message = "Qunantity is required")
    private Integer quantity;
}
