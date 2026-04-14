package com.example.agent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@SpringBootApplication
@EnableRetry
public class MultiAgentApplication {
  public static void main(String[] args) {
    SpringApplication.run(MultiAgentApplication.class, args);
  }
}
