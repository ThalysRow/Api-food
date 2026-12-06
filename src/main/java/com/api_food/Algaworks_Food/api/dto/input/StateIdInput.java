package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StateIdInput {
    @Positive(message = "The state id must be a positive number")
    @NotNull(message = "The state id is required")
    private Integer id;
}
