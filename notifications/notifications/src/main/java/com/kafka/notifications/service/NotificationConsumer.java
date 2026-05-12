package com.kafka.notifications.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kafka.notifications.model.Order;

@Service
public class NotificationConsumer {

    @KafkaListener(topics = "orders", groupId = "notification-group")
    public void consume(Order order) {
        System.out.println("Notification received: " + order.getItem());
    }
}