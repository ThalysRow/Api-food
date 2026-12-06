package com.api_food.Algaworks_Food.api.controller;

import com.api_food.Algaworks_Food.domain.service.OrderFlowService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Order flow", description = "Manage order flow")
@RestController
@RequestMapping("/orders/{orderId}")
@RequiredArgsConstructor
public class OrderFlowController {

    private final OrderFlowService orderFlowService;

    @Operation(summary = "Confirm an order")
    @PutMapping("/confirm")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void confirmOrder(@PathVariable int orderId){
        orderFlowService.confirmOrder(orderId);
    }

    @Operation(summary = "Mark an order as delivered")
    @PutMapping("/deliver")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deliverOrder(@PathVariable int orderId){
        orderFlowService.deliverOrder(orderId);
    }

    @Operation(summary = "Cancel an order")
    @PutMapping("/cancel")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelOrder(@PathVariable int orderId){
        orderFlowService.cancelOrder(orderId);
    }
}
