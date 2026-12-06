package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.CityInput;
import com.api_food.Algaworks_Food.api.dto.output.CityOutput;
import com.api_food.Algaworks_Food.domain.service.CityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Cities", description = "Manage cities")
@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {
    private final CityService cityService;

    @Operation(summary = "Create a new city", description = "Registers a city linked to an existing state")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "City created"),
            @ApiResponse(responseCode = "400", description = "Invalid request body or state not found")
    })
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public CityOutput newCity(@Valid @RequestBody CityInput city){
        return cityService.addCity(city);
    }

    @Operation(summary = "List all cities")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<CityOutput> listCities(){
        return cityService.listCities();
    }

    @Operation(summary = "Find city by ID", description = "Find a city by ID")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CityOutput findCity(@Parameter(description = "City ID", example = "1") @PathVariable int id){
        return cityService.findCity(id);
    }

    @Operation(summary = "Delete a city")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCity(@PathVariable int id){
        cityService.deleteCity(id);
    }

    @Operation(summary = "Update a city")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CityOutput updateCity(@PathVariable int id, @Valid @RequestBody CityInput city){
        return cityService.updateCity(id, city);
    }
}
