package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.KitchenInput;
import com.api_food.Algaworks_Food.api.dto.output.KitchenOutput;
import com.api_food.Algaworks_Food.api.dto.output.PageResponseOutput;
import com.api_food.Algaworks_Food.domain.service.KitchenService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(name = "Kitchens", description = "Manage kitchens")
@RestController
@RequestMapping("/kitchens")
@RequiredArgsConstructor
public class KitchenController {
    private final KitchenService kitchenService;

    @Operation(summary = "Create a kitchen")
    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    public KitchenOutput registerKitchen(@Valid @RequestBody KitchenInput input){
        return kitchenService.addKitchen(input);
    }

    @Operation(summary = "Find kitchen by ID")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KitchenOutput findKitchen(@PathVariable UUID id){
        return kitchenService.findKitchenById(id);
    }

    @Operation(summary = "List kitchens (paged)")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    @Cacheable("kitchens")
    public PageResponseOutput<KitchenOutput> listKitchens(@ParameterObject @PageableDefault(size = 10) Pageable pageable){
        return kitchenService.listKitchens(pageable);
    }

    @Operation(summary = "Delete a kitchen")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteKitchen(@PathVariable UUID id){
        kitchenService.deleteKitchen(id);
    }

    @Operation(summary = "Update a kitchen")
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public KitchenOutput updateKitchen(@PathVariable UUID id, @Valid @RequestBody KitchenInput input){
        return kitchenService.updateKitchen(id, input);
    }
}
