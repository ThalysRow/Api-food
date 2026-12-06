package com.api_food.Algaworks_Food.api.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityInput {

    @Schema(description = "City name", example = "Campinas")
    @NotBlank(message = "City name is required")
    private String name;

    @Schema(description = "State reference")
    @Valid
    @NotNull(message = "State is required")
    private StateIdInput state;
}
