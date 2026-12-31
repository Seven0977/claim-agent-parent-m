package com.claim.common.mq;

import com.claim.common.core.event.EventEnvelope;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class OutboxRecorder {

    private final JdbcTemplate jdbcTemplate;
    private final ObjectMapper objectMapper;
    private final AtomicLong ids = new AtomicLong(System.currentTimeMillis());

    public OutboxRecorder(JdbcTemplate jdbcTemplate, ObjectMapper objectMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.objectMapper = objectMapper;
    }

    public void record(EventEnvelope envelope) {
        try {
            jdbcTemplate.update(
                    """
                    INSERT INTO claim_outbox (id, event_id, event_type, payload, status, created_at)
                    VALUES (?, ?, ?, ?, 'PENDING', ?)
                    """,
                    ids.incrementAndGet(),
                    envelope.getEventId(),
                    envelope.getEventType(),
                    objectMapper.writeValueAsString(envelope),
                    Timestamp.from(envelope.getOccurredAt().toInstant())
            );
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("failed to serialize outbox payload", e);
        }
    }
}
