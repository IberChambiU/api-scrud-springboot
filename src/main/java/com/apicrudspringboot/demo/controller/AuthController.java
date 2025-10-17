package com.apicrudspringboot.demo.controller;

import com.apicrudspringboot.demo.security.PasetoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PasetoService pasetoService;

    public AuthController(PasetoService pasetoService) {
        this.pasetoService = pasetoService;
    }

    @PostMapping("/token")
    public ResponseEntity<Map<String, String>> createToken(@RequestBody Map<String, Object> body) throws Exception {
        String role = (String) body.getOrDefault("role", "user");
        String userIdStr = (String) body.getOrDefault("userId", UUID.randomUUID().toString());
        Number seconds = (Number) body.getOrDefault("durationSeconds", 600);

        UUID userId = UUID.fromString(userIdStr);
        String token = pasetoService.createToken(role, userId, Duration.ofSeconds(seconds.longValue()));

        return ResponseEntity.ok(Map.of("token", token));
    }
}
