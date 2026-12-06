package com.api_food.Algaworks_Food.api.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CityOutput {
    private int id;
    private String name;
    private StateOutput state;
}
