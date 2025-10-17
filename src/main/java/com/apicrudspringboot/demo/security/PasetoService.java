package com.apicrudspringboot.demo.security;

import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.UUID;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class PasetoService {

    // AES-GCM 256 key
    private final byte[] key;
    private final Logger log = LoggerFactory.getLogger(PasetoService.class);
    private final ObjectMapper mapper = new ObjectMapper();

    public PasetoService(@Value("${security.token.base64Key:}") String base64Key) {
        byte[] tmpKey = null;
        if (base64Key != null && !base64Key.isBlank()) {
            // try base64 decode first
            try {
                byte[] decoded = Base64.getDecoder().decode(base64Key);
                if (decoded.length == 32) {
                    tmpKey = decoded;
                    log.info("Loaded token key from configuration (base64)");
                } else {
                    log.warn("Configured base64 token key does not decode to 32 bytes");
                }
            } catch (IllegalArgumentException ex) {
                // not valid base64, maybe the user provided a plain 32-char secret
                log.debug("security.token.base64Key is not valid base64, will try raw UTF-8 bytes if length==32");
            }

            if (tmpKey == null && base64Key.length() == 32) {
                tmpKey = base64Key.getBytes(java.nio.charset.StandardCharsets.UTF_8);
                log.info("Loaded token key from configuration (raw 32-char string)");
            }
        }

        if (tmpKey == null) {
            tmpKey = new byte[32];
            new SecureRandom().nextBytes(tmpKey);
            log.warn("No valid token key configured (security.token.base64Key). Using random key; tokens will not be reproducible across restarts.");
        }

        this.key = tmpKey;
    }

    // Create a token containing JSON payload encrypted with AES-GCM
    public String createToken(String role, UUID userId, Duration duration) throws Exception {
        Instant issuedAt = Instant.now();
        Instant expiry = issuedAt.plus(duration);

        Payload payload = new Payload(role, userId, issuedAt.toEpochMilli(), expiry.toEpochMilli());
        byte[] plain = mapper.writeValueAsBytes(payload);

        byte[] nonce = new byte[12];
        new SecureRandom().nextBytes(nonce);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
        GCMParameterSpec spec = new GCMParameterSpec(128, nonce);
        cipher.init(Cipher.ENCRYPT_MODE, keySpec, spec);
        byte[] cipherText = cipher.doFinal(plain);

        ByteBuffer buf = ByteBuffer.allocate(nonce.length + cipherText.length);
        buf.put(nonce);
        buf.put(cipherText);

        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf.array());
    }

    public Payload validateToken(String tokenStr) throws Exception {
        byte[] all = Base64.getUrlDecoder().decode(tokenStr);
        if (all.length < 12) throw new IllegalArgumentException("token invalido");

        byte[] nonce = new byte[12];
        System.arraycopy(all, 0, nonce, 0, 12);
        byte[] cipherText = new byte[all.length - 12];
        System.arraycopy(all, 12, cipherText, 0, cipherText.length);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
        GCMParameterSpec spec = new GCMParameterSpec(128, nonce);
        cipher.init(Cipher.DECRYPT_MODE, keySpec, spec);
        byte[] plain = cipher.doFinal(cipherText);

        Payload p = mapper.readValue(plain, Payload.class);

        Instant now = Instant.ofEpochMilli(System.currentTimeMillis());
        if (now.isAfter(Instant.ofEpochMilli(p.expiredAt))) {
            throw new IllegalArgumentException("token expirado o invalido");
        }

        return p;
    }

    public static class Payload {
        public String role;
        public UUID userId;
        public long issuedAt;
        public long expiredAt;

        // default ctor for Jackson
        public Payload() {}

        public Payload(String role, UUID userId, long issuedAt, long expiredAt) {
            this.role = role;
            this.userId = userId;
            this.issuedAt = issuedAt;
            this.expiredAt = expiredAt;
        }
    }
}

