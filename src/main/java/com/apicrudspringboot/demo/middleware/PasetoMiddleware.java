package com.apicrudspringboot.demo.middleware;

import com.apicrudspringboot.demo.security.PasetoService;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Utility middleware helpers inspired by the Go examples.
 * Uses the application's PasetoService to validate bearer tokens.
 */
public final class PasetoMiddleware {

    public static final String BEARER = "Bearer";
    public static final String AUTH_HEADER = "Authorization";

    private PasetoMiddleware() {}

    public static String extractBearerToken(HttpServletRequest request) {
        String auth = request.getHeader(AUTH_HEADER);
        if (auth == null) return null;
        String[] parts = auth.split(" ", 2);
        if (parts.length != 2) return null;
        if (!BEARER.equalsIgnoreCase(parts[0])) return null;
        return parts[1];
    }

    public static PasetoService.Payload validate(PasetoService service, String token) throws Exception {
        if (token == null) throw new IllegalArgumentException("missing token");
        return service.validateToken(token);
    }
}
