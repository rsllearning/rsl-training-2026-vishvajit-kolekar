package com.vishvajit.inventoryservice.service;

import com.vishvajit.inventoryservice.dto.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryConsumer {

    @KafkaListener(topics = "restaurant-orders")
    public void inventoryConsumer(Order order) {
        System.out.println("Inventory Service: "+order.getOrder_id()+" "+order.getRestaurant_id());
    }
}
