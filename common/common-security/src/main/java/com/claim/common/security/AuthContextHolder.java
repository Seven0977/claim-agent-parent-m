package com.claim.common.security;

public final class AuthContextHolder {

    private static final ThreadLocal<AuthContext> HOLDER = new ThreadLocal<>();

    private AuthContextHolder() {
    }

    public static void set(AuthContext context) {
        HOLDER.set(context);
    }

    public static AuthContext get() {
        AuthContext context = HOLDER.get();
        return context == null ? AuthContext.system() : context;
    }

    public static void clear() {
        HOLDER.remove();
    }
}
