package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentMethodInput {
    @NotBlank(message = "Payment method name is required")
    private String name;
}
