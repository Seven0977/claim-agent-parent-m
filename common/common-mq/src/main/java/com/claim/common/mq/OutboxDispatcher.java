package com.claim.common.mq;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Component
public class OutboxDispatcher {

    private static final Logger log = LoggerFactory.getLogger(OutboxDispatcher.class);

    private final JdbcTemplate jdbcTemplate;
    private final RabbitTemplate rabbitTemplate;

    public OutboxDispatcher(JdbcTemplate jdbcTemplate, RabbitTemplate rabbitTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    public void dispatch() {
        List<Map<String, Object>> rows;
        try {
            rows = jdbcTemplate.queryForList(
                    "SELECT id, event_type, payload FROM claim_outbox WHERE status = 'PENDING' ORDER BY id LIMIT 20");
        } catch (Exception ex) {
            log.debug("outbox table not ready: {}", ex.getMessage());
            return;
        }
        for (Map<String, Object> row : rows) {
            try {
                String eventType = String.valueOf(row.get("event_type"));
                String payload = String.valueOf(row.get("payload"));
                rabbitTemplate.convertAndSend(MqTopology.EXCHANGE, "claim." + eventType, payload);
                jdbcTemplate.update(
                        "UPDATE claim_outbox SET status = 'PUBLISHED', published_at = ? WHERE id = ?",
                        Timestamp.from(Instant.now()),
                        row.get("id"));
            } catch (Exception ex) {
                log.warn("outbox dispatch skipped, broker unavailable: {}", ex.getMessage());
                return;
            }
        }
    }
}
