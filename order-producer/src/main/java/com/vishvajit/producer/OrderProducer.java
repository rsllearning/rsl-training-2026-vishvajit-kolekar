package com.vishvajit.producer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;

import java.util.Properties;
import java.util.concurrent.Future;

public class OrderProducer implements AutoCloseable{

    private final KafkaProducer<String, String> producer;
    private final ObjectMapper objectMapper;

    private static final String TOPIC = "restaurant-orders";

    public OrderProducer() {

        Properties properties = new Properties();

        properties.put("bootstrap.servers", "localhost:9092");

        properties.put("key.serializer",
                "org.apache.kafka.common.serialization.StringSerializer");

        properties.put("value.serializer",
                "org.apache.kafka.common.serialization.StringSerializer");

        properties.put("acks", "all");

        this.producer = new KafkaProducer<>(properties);
        this.objectMapper = new ObjectMapper().registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void publishOrder(Order order) {
        try {
            String orderJson = objectMapper.writeValueAsString(order);

            ProducerRecord<String, String> event = new ProducerRecord<>(TOPIC, order.getRestaurant_id(), orderJson);

            Future<RecordMetadata> future = producer.send(event);

            RecordMetadata metadata = future.get();

            System.out.println("Order published successfully!");
            System.out.println("Topic: " + metadata.topic());
            System.out.println("Partition: " + metadata.partition());
            System.out.println("Offset: " + metadata.offset());

        } catch( Exception e) {
            System.out.println("Error: "+e.getMessage());
        }
    }

    @Override
    public void close() {
        producer.close();
    }
}
