package com.api_food.Algaworks_Food.api.dto.output;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInOrderOutput {
    @NotNull(message = "The field id is required")
    @Positive(message = "The field id must be a positive number")
    private int id;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String name;

    @JsonIgnore
    private String description;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private BigDecimal price;

    @JsonIgnore
    private Boolean active;

    @NotNull(message = "The quantity field is required")
    @Positive(message = "The quantity field must be a positive number")
    @Digits(integer = 10, fraction = 0, message = "Use a whole number for quantity")
    @Max(value = Integer.MAX_VALUE, message = "The quantity is too large")
    private BigDecimal quantity;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private BigDecimal unitPrice;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private BigDecimal totalPrice;

    private String observations;
}
