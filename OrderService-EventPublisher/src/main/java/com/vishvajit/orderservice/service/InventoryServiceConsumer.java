package com.vishvajit.orderservice.service;

import com.vishvajit.orderservice.dto.Order;
import org.springframework.amqp.AmqpRejectAndDontRequeueException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import static com.vishvajit.orderservice.config.RabbitMQConfig.INVENTORY_QUEUE;

@Service
public class InventoryServiceConsumer {

    @RabbitListener(queues = INVENTORY_QUEUE)
    public void consumer(Order order) {

        if (isInvalidOrder(order)) {

            System.out.println("Invalid order: " + order.getOrder_id());

            throw new AmqpRejectAndDontRequeueException(
                    "Invalid order"
            );
        }

        System.out.println("InventoryService: "+order.getOrder_id());
    }

    private boolean isInvalidOrder(Order order) {
        System.out.println(order.getItem());
        return order.getItem() == null;
    }
}
