package com.example.Spring.Event.listeners;

import com.example.Spring.Event.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationListener {

    @EventListener(OrderCreatedEvent.class)
    @Order(1)
    @Async
    public void handleOrderCreated(OrderCreatedEvent event) throws InterruptedException {
        System.out.println("Sending email for Order : "+event.getOrderId());
        Thread.sleep(5000);
        System.out.println("email sent successfully : "+event.getOrderId());

    }
}
