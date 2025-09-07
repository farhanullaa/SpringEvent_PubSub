package com.example.Spring.Event.controller;

import com.example.Spring.Event.services.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{orderId}")
    public String placeOrder(@PathVariable String orderId, @RequestParam double amount){
        orderService.createdOrder(orderId, amount);
        return "Successfully order placed : "+orderId;
    }
}
