package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantInput {
    @NotBlank(message = "Restaurant name is required")
    private String name;

    @PositiveOrZero(message = "The delivery fee must be positive")
    @NotNull(message = "The delivery fee is required")
    private BigDecimal deliveryFee;

    @Valid
    @NotNull(message = "Kitchen is required")
    private KitchenIdInput kitchen;

    @Valid
    @NotNull(message = "Address is required")
    private AddressInput address;
}
