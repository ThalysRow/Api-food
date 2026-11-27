package com.api_food.Algaworks_Food.domain.listener;

import com.api_food.Algaworks_Food.domain.event.OrderCanceledEvent;
import com.api_food.Algaworks_Food.domain.model.OrderModel;
import com.api_food.Algaworks_Food.domain.service.EmailSendService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class NotificationOrderCanceledListener {

    private final EmailSendService emailSendService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void onOrderCanceled(OrderCanceledEvent event){

        OrderModel order = event.getOrder();

        var email = EmailSendService.EmailMessage.builder()
                .subject(order.getRestaurant().getName() + " Order Canceled Number: " + order.getId())
                .body("Order-canceled.html")
                .model("orders", order)
                .recipient(order.getUser().getEmail())
                .build();

        emailSendService.send(email);

    }
}
