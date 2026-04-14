package com.example.agent.kafka;

import com.example.agent.model.RequestMessage;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

  private final KafkaTemplate<String, Object> template;

  public KafkaProducerService(KafkaTemplate<String, Object> template) {
    this.template = template;
  }

  public void send(RequestMessage msg) {
    template.send("input-topic", msg.getId(), msg);
  }

  public void sendToDlq(RequestMessage msg) {
    template.send("dlq-topic", msg.getId(), msg);
  }
}
