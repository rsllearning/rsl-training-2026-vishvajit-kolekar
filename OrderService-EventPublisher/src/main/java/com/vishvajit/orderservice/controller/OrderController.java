package com.vishvajit.orderservice.controller;

import com.vishvajit.orderservice.dto.Order;
import com.vishvajit.orderservice.service.OrderServiceProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.Instant;

@Controller
@RequestMapping("/api/order")
public class OrderController {

    @Autowired
    private OrderServiceProducer orderService;

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Order order) {

        order.setOrder_time(Instant.now());
        orderService.createOrder(order);

        return ResponseEntity.ok("Order placed successfully");
    }
}
