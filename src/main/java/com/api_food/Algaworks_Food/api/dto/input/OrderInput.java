package com.api_food.Algaworks_Food.api.dto.input;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderInput {

    @Valid
    @NotNull(message =  "Restaurant id is required")
    private RestaurantIdInput restaurant;

    @Valid
    @NotNull(message = "User id is required")
    private UserIdInput user;

    @Valid
    @NotNull(message = "The payment method is required")
    private PaymentMethodIdInput paymentMethod;

    @Valid
    @NotNull(message = "The delivery address is required")
    private AddressInput deliveryAddress;

    @Valid
    @NotEmpty(message = "items must contain at least one item")
    private List<@NotNull(message = "items must not contain null entries") @Valid OrderItemInput> items;
}
