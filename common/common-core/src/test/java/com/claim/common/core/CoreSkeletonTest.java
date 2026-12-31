package com.claim.common.core;

import com.claim.common.core.api.ApiResponse;
import com.claim.common.core.error.ErrorCode;
import com.claim.common.core.idempotency.IdempotencyKeys;
import com.claim.common.core.money.MoneyFen;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class CoreSkeletonTest {

    @Test
    void moneyAddsFen() {
        assertEquals(300, MoneyFen.of(100).plus(MoneyFen.of(200)).fen());
    }

    @Test
    void llmUnavailableCode() {
        assertEquals("LLM_UNAVAILABLE", ErrorCode.LLM_UNAVAILABLE.name());
        assertEquals("LLM_UNAVAILABLE", ApiResponse.fail(ErrorCode.LLM_UNAVAILABLE).getCode());
    }

    @Test
    void idempotencyHashChangesWithBody() {
        String a = IdempotencyKeys.hash("POST", "/x", "a".getBytes());
        String b = IdempotencyKeys.hash("POST", "/x", "b".getBytes());
        assertNotEquals(a, b);
    }
}
