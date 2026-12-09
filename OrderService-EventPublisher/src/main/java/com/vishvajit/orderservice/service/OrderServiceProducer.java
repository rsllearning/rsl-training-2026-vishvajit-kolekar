package com.vishvajit.orderservice.service;

import com.vishvajit.orderservice.config.RabbitMQConfig;
import com.vishvajit.orderservice.dto.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;

@Service
public class OrderServiceProducer {

    @Autowired
    public RabbitTemplate rabbitTemplate;

    public void createOrder(Order order) {

      rabbitTemplate.convertAndSend(
              RabbitMQConfig.EXCHANGE,
              "rabbitMQ.order.created."+order.getCategory(),
              order,
              msg -> {
                  msg.getMessageProperties().setMessageId(order.getOrder_id());
                  System.out.println("msg: "+msg);
                  return msg;}
      );
    }
}
