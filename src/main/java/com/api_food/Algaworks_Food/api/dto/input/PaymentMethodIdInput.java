package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PaymentMethodIdInput {

    @Positive(message = "The payment method needs to be positive.")
    @NotNull(message = "The payment method is required")
    private Integer id;
}
