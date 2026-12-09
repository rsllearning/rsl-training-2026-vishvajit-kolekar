package com.vishvajit.orderservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "orders.rabbitMQ.exchange.v1";
    public static final String INVENTORY_QUEUE = "rabbitMQ.order.inventory.queue.v1";
    public static final String ANALYTICS_QUEUE = "rabbitMQ.order.analytics.queue.v1";
    public static final String ROUTING_KEY = "rabbitMQ.order.created.*";

    public static final String DLX = "orders.dlx.v1";
    public static final String DLQ = "orders.dlq.v1";
    public static final String DLQ_ROUTING_KEY = "order.invalid";

    @Bean
    public TopicExchange ecommerceExchange() {
        return new TopicExchange(EXCHANGE);
    }

    @Bean
    public DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX);
    }

    private QueueBuilder withDLX(QueueBuilder builder) {
        return builder
                .withArgument("x-dead-letter-exchange", DLX)
                .withArgument("x-dead-letter-routing-key", DLQ_ROUTING_KEY);
    }

    @Bean
    public Queue inventoryQueue() {
        return withDLX(QueueBuilder.durable(INVENTORY_QUEUE)).build();
    }

    @Bean
    public Queue analyticsQueue() {
        return withDLX(QueueBuilder.durable(ANALYTICS_QUEUE)).build();
    }

    @Bean
    public Queue deadLetterQueue() {
        return QueueBuilder.durable(DLQ).build();
    }

    @Bean
    public Binding inventoryBinding() {
        return BindingBuilder.bind(inventoryQueue())
                .to(ecommerceExchange())
                .with("rabbitMQ.order.created.electronics");
    }

    @Bean
    public Binding analyticsBinding() {
        return BindingBuilder.bind(analyticsQueue())
                .to(ecommerceExchange())
                .with(ROUTING_KEY);
    }

    @Bean
    public Binding deadLetterBinding() {
        return BindingBuilder.bind(deadLetterQueue())
                .to(deadLetterExchange())
                .with(DLQ_ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}
