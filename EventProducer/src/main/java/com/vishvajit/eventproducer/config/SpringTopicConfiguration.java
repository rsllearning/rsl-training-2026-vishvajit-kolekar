package com.vishvajit.eventproducer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringTopicConfiguration {

    @Bean
    public NewTopic createTopic() {
        return new NewTopic("userRegistration", 3, (short) 1);
    }
}
