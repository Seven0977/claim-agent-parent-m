package com.claim.common.resilience;

public class BulkheadSpec {
    private int maxConcurrentCalls = 16;

    public int getMaxConcurrentCalls() {
        return maxConcurrentCalls;
    }

    public void setMaxConcurrentCalls(int maxConcurrentCalls) {
        this.maxConcurrentCalls = maxConcurrentCalls;
    }
}
