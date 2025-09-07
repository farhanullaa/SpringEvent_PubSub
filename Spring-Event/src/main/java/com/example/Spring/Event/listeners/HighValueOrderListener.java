package com.example.Spring.Event.listeners;

import com.example.Spring.Event.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class HighValueOrderListener {

    @EventListener(condition = "#event.amount > 1000")
    public void HandleHighvalueOrder(OrderCreatedEvent event)
    {
        System.out.println("High value order detected: "+event.getOrderId()+" Amount : "+event.getAmount());
    }
}
