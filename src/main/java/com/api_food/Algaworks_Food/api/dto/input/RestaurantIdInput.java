package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class RestaurantIdInput {

    @NotNull(message = "Restaurant id is required")
    private UUID id;
}
