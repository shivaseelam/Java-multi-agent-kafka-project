package com.example.agent.agents;

import org.springframework.stereotype.Component;

@Component
public class EvaluatorAgent {

  public String evaluate(String plan, String result) {
    // TODO: replace with LLM judge
    if (result == null || result.isEmpty()) return "FAIL";
    return "PASS";
  }
}
