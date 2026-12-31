# claim-agent-parent-m

车险智能理赔。模块放在仓库根目录，不另套 `claim-agent-code/`。

## 技术栈

- Java 21，Spring Boot 3.3.13，Spring Cloud 2023.0.5
- MyBatis-Plus 3.5.9，Flyway（随 Boot）
- Resilience4j 2.2.0，ShedLock 6.12.0（Redis）
- LangGraph4j 1.8.27，LangChain4j 1.25.0
- 默认模型 Ollama，DeepSeek 关闭

## 模块

- `common/`：`common-core`、`common-web`、`common-security`、`common-mybatis`、`common-redis`、`common-mq`、`common-feign`、`common-resilience`、`common-observability`
- `agent-gateway/`、`agent-orchestrator/`（包名 `com.claim.agentorchestrator`）
- `case-service/`、`claim-service/`、`policy-service/`、`risk-service/`
- `payment-service/`、`knowledge-service/`、`notification-service/`、`event-service/`
- `llm-gateway/`
- `claim-bootstrap/`：唯一可运行入口，默认 Profile `local`，监听 8080

其余模块只打普通 jar，不能单独启动。

## 中间件

```bash
docker compose up -d
docker compose --profile ollama up -d
```

- MySQL 5.7.34 `:3306`
- pgvector pg16 `:5432`
- Redis 7 `:6379`
- RabbitMQ 3.13-management `:5672` / `:15672`
- Ollama（profile `ollama`）`:11434`

`local` Profile 使用 H2 mock 库。Ollama 未启动时应用仍可启动，调用 LLM 返回 `LLM_UNAVAILABLE`。

## 启动与测试

```bash
mvn -pl claim-bootstrap -am spring-boot:run -Dspring-boot.run.profiles=local
mvn -pl claim-bootstrap -am test
```

文档见 `docs/`。
