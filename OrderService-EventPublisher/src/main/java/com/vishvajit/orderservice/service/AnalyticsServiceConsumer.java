package com.vishvajit.orderservice.service;

import com.vishvajit.orderservice.dto.Order;
import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.vishvajit.orderservice.config.RabbitMQConfig.ANALYTICS_QUEUE;

@Service
public class AnalyticsServiceConsumer {

    @RabbitListener(queues = ANALYTICS_QUEUE)
    public void consumer(Order order) {

        if (isInvalidOrder(order)) {

            System.out.println("Invalid order: " + order.getOrder_id());

            throw new AmqpRejectAndDontRequeueException(
                    "Invalid order"
            );
        }

        System.out.println("AnalyticsService: "+order.getOrder_id());
    }

    private boolean isInvalidOrder(Order order) {
        return order.getItem() == null || order.getItem().isEmpty();
    }
}
