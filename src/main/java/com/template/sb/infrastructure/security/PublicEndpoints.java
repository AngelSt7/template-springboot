package com.template.sb.infrastructure.security;

public final class PublicEndpoints {

    private PublicEndpoints() {}

    public static final String[] PERMIT_ALL = {
        "/auth/**",
        "/swagger-ui/**",
        "/v3/api-docs/**",
        "/oauth2/**",
        "/login/oauth2/**"
    };

    public static boolean isPublic(String path) {
        return path.startsWith("/api/auth")
            || path.startsWith("/swagger-ui")
            || path.startsWith("/v3/api-docs")
            || path.startsWith("/oauth2")
            || path.startsWith("/login/oauth2");
    }
}