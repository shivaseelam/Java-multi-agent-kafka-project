package com.example.agent.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

  @Bean
  public NewTopic inputTopic() {
    return new NewTopic("input-topic", 1, (short)1);
  }

  @Bean
  public NewTopic dlqTopic() {
    return new NewTopic("dlq-topic", 1, (short)1);
  }
}
