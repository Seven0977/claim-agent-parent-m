package com.claim.common.resilience;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResilientReadsTest {

    @Test
    void failOpenReturnsFallback() {
        String value = ResilientReads.failOpen(() -> {
            throw new IllegalStateException("down");
        }, "fallback");
        assertEquals("fallback", value);
    }
}
