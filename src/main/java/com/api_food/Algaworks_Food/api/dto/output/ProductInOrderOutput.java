package com.api_food.Algaworks_Food.api.dto.output;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductInOrderOutput {
    private int id;

    private String name;

    @JsonIgnore
    private String description;

    private BigDecimal price;

    @JsonIgnore
    private Boolean active;

    private BigDecimal quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;

    private String observations;
}
