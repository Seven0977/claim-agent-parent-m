package com.claim.common.resilience;

import io.github.resilience4j.bulkhead.Bulkhead;
import io.github.resilience4j.bulkhead.BulkheadConfig;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterConfig;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class ResilienceSupport {

    public Retry retry(String name, RetrySpec spec) {
        return Retry.of(name, RetryConfig.custom()
                .maxAttempts(spec.getMaxAttempts())
                .waitDuration(Duration.ofMillis(spec.getWaitMillis()))
                .retryOnException(ResilienceFailures::retryable)
                .build());
    }

    public CircuitBreaker circuitBreaker(String name, CircuitSpec spec) {
        return CircuitBreaker.of(name, CircuitBreakerConfig.custom()
                .failureRateThreshold(spec.getFailureRateThreshold())
                .slidingWindowSize(spec.getSlidingWindowSize())
                .build());
    }

    public RateLimiter rateLimiter(String name, RateLimitSpec spec) {
        return RateLimiter.of(name, RateLimiterConfig.custom()
                .limitForPeriod(spec.getLimitForPeriod())
                .limitRefreshPeriod(Duration.ofMillis(spec.getRefreshMillis()))
                .timeoutDuration(Duration.ofMillis(spec.getRefreshMillis()))
                .build());
    }

    public Bulkhead bulkhead(String name, BulkheadSpec spec) {
        return Bulkhead.of(name, BulkheadConfig.custom()
                .maxConcurrentCalls(spec.getMaxConcurrentCalls())
                .build());
    }
}
