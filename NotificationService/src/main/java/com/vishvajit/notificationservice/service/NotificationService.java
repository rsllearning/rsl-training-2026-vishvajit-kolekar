package com.vishvajit.notificationservice.service;

import com.vishvajit.notificationservice.dto.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "restaurant-orders")
    public void sendNotification(Order order) {
        System.out.println("Notification service: "+order.getOrder_id()+" "+order.getRestaurant_id());
    }
}
