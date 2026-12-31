package com.claim.common.core.error;

public enum ErrorCode {
    SUCCESS("OK"),
    VALIDATION_ERROR("请求参数不合法"),
    UNAUTHORIZED("未授权"),
    IDEMPOTENT_CONFLICT("幂等键冲突"),
    LLM_UNAVAILABLE("LLM_UNAVAILABLE"),
    INTERNAL_ERROR("内部错误");

    private final String message;

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
