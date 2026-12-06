package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CityIdInput {

    @Positive(message = "The city id needs to be positive")
    @NotNull(message = "The city id is required")
    private Integer id;
}
