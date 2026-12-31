package com.claim.common.observability;

import com.claim.common.core.trace.TraceIds;
import com.claim.common.security.AuthContextHolder;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 30)
public class ObservabilityMdcFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        MDC.put(TraceIds.MDC_KEY, TraceIds.currentOrCreate());
        MDC.put("operatorId", AuthContextHolder.get().getOperatorId());
        try {
            filterChain.doFilter(request, response);
        } finally {
            MDC.remove("operatorId");
        }
    }
}
