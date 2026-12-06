package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.ProductInput;
import com.api_food.Algaworks_Food.api.dto.output.ProductOutput;
import com.api_food.Algaworks_Food.domain.service.ProductService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Products", description = "Manage products")
@RestController
@RequestMapping("/restaurants/{restaurantId}/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @Operation(summary = "Create a product in a restaurant")
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public ProductOutput createProduct(@PathVariable UUID restaurantId,
                                       @Valid @RequestBody ProductInput input) {
       return productService.createProduct(restaurantId, input);
    }

    @Operation(summary = "List the products of a restaurant")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public List<ProductOutput> listProductsRestaurant(@PathVariable UUID restaurantId,
                                                      @RequestParam (required = false) Boolean listDisabledProducts) {
        return productService.listProductsInRestaurant(restaurantId, listDisabledProducts);
    }

    @Operation(summary = "Find a product of a restaurant")
    @GetMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ProductOutput findProductInRestaurant(@PathVariable UUID restaurantId,
                                                                  @PathVariable int productId) {
       return productService.findProductInRestaurant(restaurantId, productId);
    }

    @Operation(summary = "Update a product of a restaurant")
    @PutMapping("/{productId}")
    @ResponseStatus(HttpStatus.OK)
    public ProductOutput updateProductRestaurant(@PathVariable UUID restaurantId,
                                                 @PathVariable int productId,
                                                 @Valid @RequestBody ProductInput input) {
       return productService.updateProductInRestaurant(restaurantId, productId, input);
    }
}
