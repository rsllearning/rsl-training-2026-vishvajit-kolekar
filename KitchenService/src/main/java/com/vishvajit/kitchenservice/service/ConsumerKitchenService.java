package com.vishvajit.kitchenservice.service;

import com.vishvajit.kitchenservice.dto.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerKitchenService {

    @KafkaListener(topics = "restaurant-orders")
    public void listner(Order order) {

        System.out.println("KitchenService: "+order.getOrder_id()+", "+order.getRestaurant_id());
    }
}
