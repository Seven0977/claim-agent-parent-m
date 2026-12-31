package com.claim.common.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 20)
public class AuthContextFilter extends OncePerRequestFilter {

    public static final String OPERATOR_ID_HEADER = "X-Operator-Id";
    public static final String OPERATOR_TYPE_HEADER = "X-Operator-Type";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String operatorId = request.getHeader(OPERATOR_ID_HEADER);
        String operatorType = request.getHeader(OPERATOR_TYPE_HEADER);
        AuthContext context = AuthContext.system();
        if (operatorId != null && !operatorId.isBlank()) {
            OperatorType type = OperatorType.USER;
            if (operatorType != null && !operatorType.isBlank()) {
                type = OperatorType.valueOf(operatorType.trim().toUpperCase());
            }
            context = new AuthContext(operatorId, type);
        }
        AuthContextHolder.set(context);
        try {
            filterChain.doFilter(request, response);
        } finally {
            AuthContextHolder.clear();
        }
    }
}
