package com.api_food.Algaworks_Food.api.dto.input;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class KitchenIdInput {
    @NotNull(message = "The kitchen id is required")
    private UUID id;
}
