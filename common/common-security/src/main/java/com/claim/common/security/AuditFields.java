package com.claim.common.security;

import com.claim.common.core.time.ClaimTimes;

import java.time.OffsetDateTime;

public class AuditFields {

    private String createdBy;
    private OffsetDateTime createdAt;
    private String updatedBy;
    private OffsetDateTime updatedAt;

    public static AuditFields stampNew() {
        AuditFields fields = new AuditFields();
        String operator = AuthContextHolder.get().getOperatorId();
        OffsetDateTime now = ClaimTimes.now();
        fields.createdBy = operator;
        fields.createdAt = now;
        fields.updatedBy = operator;
        fields.updatedAt = now;
        return fields;
    }

    public void stampUpdate() {
        this.updatedBy = AuthContextHolder.get().getOperatorId();
        this.updatedAt = ClaimTimes.now();
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
