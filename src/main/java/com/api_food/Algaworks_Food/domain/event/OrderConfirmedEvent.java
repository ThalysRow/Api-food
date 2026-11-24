package com.api_food.Algaworks_Food.domain.event;

import com.api_food.Algaworks_Food.domain.model.OrderModel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class OrderConfirmedEvent {

    private OrderModel order;
}
