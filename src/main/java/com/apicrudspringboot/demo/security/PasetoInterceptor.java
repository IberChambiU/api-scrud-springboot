package com.apicrudspringboot.demo.security;

import com.apicrudspringboot.demo.middleware.PasetoMiddleware;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.lang.reflect.Method;

@Component
public class PasetoInterceptor implements HandlerInterceptor {

    private final PasetoService pasetoService;

    public PasetoInterceptor(PasetoService pasetoService) {
        this.pasetoService = pasetoService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        boolean required = false;

        if (handler instanceof HandlerMethod hm) {
            Method method = hm.getMethod();
            if (method.isAnnotationPresent(RequirePaseto.class) || hm.getBeanType().isAnnotationPresent(RequirePaseto.class)) {
                required = true;
            }
        }

        if (!required) return true;
        // If a previous component (the filter) already validated and attached the payload, use it.
        Object existing = request.getAttribute("pasetoPayload");
        if (existing instanceof PasetoService.Payload) {
            return true;
        }

        String token = PasetoMiddleware.extractBearerToken(request);
        if (token == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing token");
            return false;
        }

        try {
            PasetoService.Payload payload = pasetoService.validateToken(token);
            request.setAttribute("pasetoPayload", payload);
            return true;
        } catch (Exception ex) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid token: " + ex.getMessage());
            return false;
        }
    }
}
