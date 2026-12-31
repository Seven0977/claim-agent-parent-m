package com.claim.common.core.trace;

import java.util.UUID;

public final class TraceIds {

    public static final String HEADER = "X-Trace-Id";
    public static final String MDC_KEY = "traceId";

    private static final ThreadLocal<String> HOLDER = new ThreadLocal<>();

    private TraceIds() {
    }

    public static String newId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static void set(String traceId) {
        HOLDER.set(traceId);
    }

    public static String current() {
        return HOLDER.get();
    }

    public static String currentOrCreate() {
        String current = HOLDER.get();
        if (current == null || current.isBlank()) {
            current = newId();
            HOLDER.set(current);
        }
        return current;
    }

    public static void clear() {
        HOLDER.remove();
    }
}
