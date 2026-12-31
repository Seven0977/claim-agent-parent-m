package com.claim.common.resilience;

public final class ResilienceFailures {

    private ResilienceFailures() {
    }

    public static boolean retryable(Throwable error) {
        return !(error instanceof IllegalArgumentException);
    }

    public static boolean timeout(Throwable error) {
        return error instanceof java.util.concurrent.TimeoutException
                || (error.getMessage() != null && error.getMessage().toLowerCase().contains("timeout"));
    }
}
