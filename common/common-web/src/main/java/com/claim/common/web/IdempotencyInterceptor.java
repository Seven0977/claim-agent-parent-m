package com.claim.common.web;

import com.claim.common.core.error.ErrorCode;
import com.claim.common.core.exception.BizException;
import com.claim.common.core.idempotency.IdempotencyKeys;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class IdempotencyInterceptor implements HandlerInterceptor {

    private final Map<String, String> seen = new ConcurrentHashMap<>();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String key = request.getHeader(IdempotencyKeys.HEADER);
        if (key == null || key.isBlank()) {
            return true;
        }
        byte[] body = (byte[]) request.getAttribute(CachedBodyFilter.CACHED_BODY_ATTR);
        if (body == null) {
            body = new byte[0];
        }
        String hash = IdempotencyKeys.hash(request.getMethod(), request.getRequestURI(), body);
        String previous = seen.putIfAbsent(key, hash);
        if (previous != null && !previous.equals(hash)) {
            throw new BizException(ErrorCode.IDEMPOTENT_CONFLICT);
        }
        return true;
    }
}
