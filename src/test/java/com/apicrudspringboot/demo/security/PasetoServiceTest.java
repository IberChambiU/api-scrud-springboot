package com.apicrudspringboot.demo.security;

import java.time.Duration;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PasetoServiceTest {

    @Test
    public void createAndValidateToken() throws Exception {
    // use the same 32-char dev key defined in application.properties for reproducible tokens
    PasetoService service = new PasetoService("0123456789ABCDEF0123456789ABCDEF");
        UUID userId = UUID.randomUUID();
        String token = service.createToken("admin", userId, Duration.ofMinutes(60));
        assertNotNull(token);
        System.out.println("Generated Token: " + token);
        PasetoService.Payload p = service.validateToken(token);
        assertNotNull(p);
        assertEquals("admin", p.role);
        assertEquals(userId, p.userId);
    }

    @Test
    public void expiredTokenShouldFail() throws Exception {
    PasetoService service = new PasetoService("0123456789ABCDEF0123456789ABCDEF");
        UUID userId = UUID.randomUUID();
        String token = service.createToken("admin", userId, Duration.ofSeconds(-10));
        assertNotNull(token);

        Exception ex = assertThrows(Exception.class, () -> service.validateToken(token));
        assertTrue(ex.getMessage().toLowerCase().contains("expir") || ex instanceof IllegalArgumentException);
    }
}
