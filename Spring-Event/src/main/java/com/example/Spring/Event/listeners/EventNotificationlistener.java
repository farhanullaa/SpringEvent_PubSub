package com.example.Spring.Event.listeners;

import com.example.Spring.Event.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class EventNotificationlistener {

    @EventListener(OrderCreatedEvent.class)
    @Order(2)
    @Async
    public void logOrderCreated(OrderCreatedEvent event) throws InterruptedException {
        System.out.println("Order placed by OrderId : "+event.getOrderId());
        Thread.sleep(5000);
        System.out.println("Order placed successfully : "+event.getOrderId());
    }
}
