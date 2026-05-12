package com.kafka.orders.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.kafka.orders.model.Order;
import com.kafka.orders.service.OrderProducer;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderProducer producer;

    @PostMapping
    public String placeOrder(@RequestBody Order order) {
        producer.sendOrder(order);
        return "Order placed successfully!";
    }
}