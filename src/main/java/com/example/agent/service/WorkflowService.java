package com.example.agent.service;

import com.example.agent.agents.PlannerAgent;
import com.example.agent.agents.ExecutorAgent;
import com.example.agent.agents.EvaluatorAgent;
import com.example.agent.model.AgentState;
import org.springframework.stereotype.Service;

@Service
public class WorkflowService {

  private final PlannerAgent planner;
  private final ExecutorAgent executor;
  private final EvaluatorAgent evaluator;

  public WorkflowService(PlannerAgent planner, ExecutorAgent executor, EvaluatorAgent evaluator) {
    this.planner = planner;
    this.executor = executor;
    this.evaluator = evaluator;
  }

  public AgentState run(String input) {
    AgentState state = new AgentState();
    state.setInput(input);
    state.setRetryCount(0);

    while (true) {
      state.setPlan(planner.plan(state.getInput()));
      state.setExecutionResult(executor.execute(state.getPlan()));
      state.setEvaluation(evaluator.evaluate(state.getPlan(), state.getExecutionResult()));

      if ("PASS".equalsIgnoreCase(state.getEvaluation())) {
        return state;
      }

      if (state.getRetryCount() >= 2) {
        throw new RuntimeException("Evaluation failed after retries");
      }

      state.setRetryCount(state.getRetryCount() + 1);
    }
  }
}
