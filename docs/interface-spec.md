# 接口规范（骨架）

本阶段只约定统一响应与骨架探活，不展开理赔业务 API。

## 统一响应

`ApiResponse`：

- `code`：业务码，成功为 `SUCCESS`
- `message`：说明
- `data`：载荷
- `traceId`：与请求头 `X-Trace-Id` 一致

分页使用 `PageResult`：`records`、`total`、`page`、`size`。

## 请求头

- `X-Trace-Id`：缺失时由 `TraceIdFilter` 生成
- `Idempotency-Key`：写操作幂等键，请求体由 `CachedBodyFilter` 缓存后参与 hash
- `X-Operator-Id` / `X-Operator-Type`：调用方上下文

## 骨架入口

- `GET /actuator/health`：进程健康
- `POST /internal/llm/complete`：骨架 LLM 探活。Ollama 不可用时 `code=LLM_UNAVAILABLE`

默认监听 `8080`，默认 Profile `local`。
