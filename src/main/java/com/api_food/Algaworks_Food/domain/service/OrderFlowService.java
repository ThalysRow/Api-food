package com.api_food.Algaworks_Food.domain.service;

import com.api_food.Algaworks_Food.domain.model.OrderModel;
import com.api_food.Algaworks_Food.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrderFlowService {

    private final OrderService orderService;
    private final OrderRepository orderRepository;

    @Transactional
    public void confirmOrder(int orderId){
        OrderModel order = orderService.returnOrderModel(orderId);

        order.confirm();

        orderRepository.save(order);

    }

    @Transactional
    public void deliverOrder(int orderId){
        OrderModel order = orderService.returnOrderModel(orderId);
         order.deliver();
    }

    @Transactional
    public void cancelOrder(int orderId){
        OrderModel order = orderService.returnOrderModel(orderId);

        order.cancel();

        orderRepository.save(order);
    }
}
