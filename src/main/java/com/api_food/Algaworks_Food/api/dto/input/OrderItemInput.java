package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;


@Data
public class OrderItemInput {

    @Positive(message = "The field productId must be a positive number")
    @NotNull(message = "The field productId is required")
    private Integer productId;

    @NotNull(message = "The field quantity is required")
    @Positive(message = "The field quantity must be a positive number")
    @Digits(integer = 10, fraction = 0, message = "Use a whole number for quantity")
    @Max(value = Integer.MAX_VALUE, message = "The quantity is too large")
    private BigDecimal quantity;

    private String observations;
}
