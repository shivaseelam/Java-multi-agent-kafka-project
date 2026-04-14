# Spring Boot Multi-Agent (Planner-Executor-Evaluator) with Kafka, Redis, Retry, DLQ

## Features
- Multi-agent orchestration (Planner → Executor → Evaluator)
- Kafka producer/consumer with DLQ
- Redis idempotency
- Retry with exponential backoff
- Spring Boot 3 (Java 17)
- Docker + docker-compose

## Run
1) Build & start infra + app:
   docker-compose up --build

2) Send a request:
   POST http://localhost:8080/process
   Body:
   {
     "id": "txn-1",
     "input": "Check if transaction is fraudulent and approve if safe"
   }

## Notes
- Replace stubbed LLM calls in agents with real provider (OpenAI/Azure/Bedrock).
- Tune Kafka partitions/replication for production.
