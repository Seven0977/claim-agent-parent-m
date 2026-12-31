# 数据库设计（骨架）

## 中间件

| 组件 | 用途 | 端口 |
| --- | --- | --- |
| MySQL 5.7.34 | 业务库（dev/prod） | 3306 |
| pgvector pg16 | 知识向量（后续） | 5432 |
| Redis 7 | 缓存与 ShedLock | 6379 |
| RabbitMQ 3.13 | 领域事件 | 5672 / 15672 |

`local` Profile 加载 H2 mock，不依赖本机 MySQL。

## 骨架表

### claim_outbox

本地消息表，供 `OutboxRecorder` 落库、`OutboxDispatcher` 投递。

| 列 | 类型 | 说明 |
| --- | --- | --- |
| id | BIGINT | 主键 |
| event_id | VARCHAR(64) | 事件 ID |
| event_type | VARCHAR(128) | 事件类型 |
| payload | TEXT | 信封 JSON |
| status | VARCHAR(32) | PENDING / PUBLISHED |
| created_at | TIMESTAMP | 创建时间 |
| published_at | TIMESTAMP | 投递时间 |

迁移脚本：`claim-bootstrap/src/main/resources/db/migration`。
`local` 另加载 `db/mock`。

业务表待后续设计，本阶段不建理赔主数据表。
