package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.api.dto.input.OrderFilterInput;
import com.api_food.Algaworks_Food.api.dto.input.OrderInput;
import com.api_food.Algaworks_Food.api.dto.output.OrderOutput;
import com.api_food.Algaworks_Food.api.dto.output.OrderResumeOutput;
import com.api_food.Algaworks_Food.api.dto.output.PageResponseOutput;
import com.api_food.Algaworks_Food.domain.service.OrderService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Orders", description = "Manage orders")
@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Create a new order")
    @PostMapping("/new")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderOutput addNewOrder(@Valid @RequestBody OrderInput input) {
        return orderService.createNewOrder(input);
    }

    @Operation(summary = "Find order by ID")
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public OrderOutput findOrderById(@PathVariable Integer id){
        return orderService.findOrderById(id);
    }

    @Operation(summary = "Search orders with filters (paged)")
    @GetMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    public PageResponseOutput<OrderResumeOutput> searchOrders(@ParameterObject @ModelAttribute OrderFilterInput filter,
                                                            @ParameterObject @PageableDefault(size = 10) Pageable pageable) {
        return orderService.listOrders(filter, pageable);
    }
}
