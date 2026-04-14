package com.example.agent.kafka;

import com.example.agent.model.RequestMessage;
import com.example.agent.service.WorkflowService;
import com.example.agent.core.RedisService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

  private final WorkflowService workflow;
  private final RedisService redis;
  private final KafkaProducerService producer;

  public KafkaConsumerService(WorkflowService workflow, RedisService redis, KafkaProducerService producer) {
    this.workflow = workflow;
    this.redis = redis;
    this.producer = producer;
  }

  @KafkaListener(topics = "input-topic", groupId = "agent-group")
  public void listen(RequestMessage msg) {
    String key = "msg:" + msg.getId();

    if (redis.isProcessed(key)) return;

    int maxRetries = 3;
    int attempt = 0;

    while (attempt < maxRetries) {
      try {
        workflow.run(msg.getInput());
        redis.markProcessed(key);
        return;
      } catch (Exception ex) {
        attempt++;
        try { Thread.sleep((long)Math.pow(2, attempt) * 1000L); } catch (InterruptedException ignored) {}
      }
    }

    producer.sendToDlq(msg);
  }
}
