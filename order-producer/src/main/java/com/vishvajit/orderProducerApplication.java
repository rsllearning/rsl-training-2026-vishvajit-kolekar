package com.vishvajit;

import com.vishvajit.producer.Order;
import com.vishvajit.producer.OrderProducer;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

public class orderProducerApplication {
    public static void main(String[] args) {

        if(args.length != 5) {
            System.out.println("Incorrect arguments");
            System.out.println("Required: orderId restaurantId customerName items orderStatus");
            return;
        }

        String orderId = args[0];
        String restaurantId = args[1];
        String customerName = args[2];

        List<String> items = Arrays.asList(args[3].split(","));

        String status = args[4];

        Instant time = Instant.now();

        Order order = new Order(orderId, restaurantId, customerName, items, time, status);

        try(OrderProducer orderProducer = new OrderProducer()) {
            orderProducer.publishOrder(order);
        }
    }
}