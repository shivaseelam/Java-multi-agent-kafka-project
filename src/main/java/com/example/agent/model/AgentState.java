package com.example.agent.model;

public class AgentState {
  private String input;
  private String plan;
  private String executionResult;
  private String evaluation;
  private int retryCount;

  public String getInput() { return input; }
  public void setInput(String input) { this.input = input; }

  public String getPlan() { return plan; }
  public void setPlan(String plan) { this.plan = plan; }

  public String getExecutionResult() { return executionResult; }
  public void setExecutionResult(String executionResult) { this.executionResult = executionResult; }

  public String getEvaluation() { return evaluation; }
  public void setEvaluation(String evaluation) { this.evaluation = evaluation; }

  public int getRetryCount() { return retryCount; }
  public void setRetryCount(int retryCount) { this.retryCount = retryCount; }
}
