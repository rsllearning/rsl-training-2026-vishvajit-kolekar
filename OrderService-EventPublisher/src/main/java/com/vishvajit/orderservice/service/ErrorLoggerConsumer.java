package com.vishvajit.orderservice.service;


import com.vishvajit.orderservice.config.RabbitMQConfig;
import com.vishvajit.orderservice.dto.Order;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ErrorLoggerConsumer {

    @RabbitListener(queues = RabbitMQConfig.DLQ)
    public void consume(Order order) {

        System.out.println(
                "Error Logger: Invalid order "
                        + order.getOrder_id() + order.getItem()
                        + " routed to DLX"
        );
    }
}

