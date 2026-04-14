package com.example.agent.agents;

import org.springframework.stereotype.Component;

@Component
public class ExecutorAgent {

  public String execute(String plan) {
    // TODO: integrate real tools/APIs
    if (plan.toLowerCase().contains("fraud")) {
      return "Fraud risk LOW";
    }
    return "Executed plan successfully";
  }
}
