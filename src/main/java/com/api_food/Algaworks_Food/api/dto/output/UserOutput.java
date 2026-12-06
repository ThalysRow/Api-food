package com.api_food.Algaworks_Food.api.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOutput {
    private UUID id;
    private String name;
    private String email;
    private OffsetDateTime dateCreated;
    private OffsetDateTime dateUpdated;
}
