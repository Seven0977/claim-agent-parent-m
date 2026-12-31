# 状态机设计（骨架说明）

本阶段不实现理赔状态流转，只固定后续要对齐的主路径，避免模块各自发明状态名。

## 案件主路径

`REPORTED` → `REGISTERED` → `SURVEYING` → `ASSESSING` → `APPROVING` → `PAYING` → `CLOSED`

旁路：

- `REJECTED`：核赔拒绝
- `CANCELLED`：报案取消

## 约束

- 状态变更由 `case-service` 持有，其它服务只发事件
- 事件信封使用 `EventEnvelope`，投递走 `claim_outbox`
- 金额单位为分，类型 `MoneyFen`
- 时间按 `Asia/Shanghai`

具体守卫条件、补偿和人工任务在业务实现阶段补齐。
