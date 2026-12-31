package com.claim.common.core.event;

import com.claim.common.core.time.ClaimTimes;
import com.claim.common.core.trace.TraceIds;

import java.time.OffsetDateTime;
import java.util.UUID;

public class EventEnvelope {

    private String eventId;
    private String eventType;
    private OffsetDateTime occurredAt;
    private String traceId;
    private String payload;

    public EventEnvelope() {
    }

    public static EventEnvelope of(String eventType, String payload) {
        EventEnvelope envelope = new EventEnvelope();
        envelope.eventId = UUID.randomUUID().toString().replace("-", "");
        envelope.eventType = eventType;
        envelope.occurredAt = ClaimTimes.now();
        envelope.traceId = TraceIds.currentOrCreate();
        envelope.payload = payload;
        return envelope;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public OffsetDateTime getOccurredAt() {
        return occurredAt;
    }

    public void setOccurredAt(OffsetDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}
