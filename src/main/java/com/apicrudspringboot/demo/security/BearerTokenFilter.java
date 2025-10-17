package com.apicrudspringboot.demo.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(1)
public class BearerTokenFilter extends HttpFilter {

    private final PasetoService pasetoService;

    public BearerTokenFilter(PasetoService pasetoService) {
        this.pasetoService = pasetoService;
    }

    @Override
    protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        String auth = request.getHeader("Authorization");
        // If there's no Authorization header, do not block here — let the interceptor decide per-handler.
        if (auth == null || auth.isBlank()) {
            chain.doFilter(request, response);
            return;
        }

        // If Authorization header exists but is not a Bearer token, ignore and continue.
        if (!auth.startsWith("Bearer ")) {
            chain.doFilter(request, response);
            return;
        }

        String token = auth.substring("Bearer ".length());
        try {
            PasetoService.Payload payload = pasetoService.validateToken(token);
            // attach the payload to the request so the interceptor/controllers can use it
            request.setAttribute("pasetoPayload", payload);
        } catch (Exception ex) {
            // Token was present but invalid -> respond 401
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid token: " + ex.getMessage());
            return;
        }

        chain.doFilter(request, response);
    }
}
