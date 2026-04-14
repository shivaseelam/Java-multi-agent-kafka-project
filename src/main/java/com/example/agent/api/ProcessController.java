package com.example.agent.api;

import com.example.agent.model.RequestMessage;
import com.example.agent.kafka.KafkaProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
public class ProcessController {

  private final KafkaProducerService producer;

  public ProcessController(KafkaProducerService producer) {
    this.producer = producer;
  }

  @PostMapping("/process")
  public String process(@RequestBody RequestMessage req) {
    producer.send(req);
    return "sent";
  }
}
