package com.senati.itanesturismoapi.controller.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.typesafe.config.Config;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Singleton
public class JwtProvider {

    private final SecretKey key;
    private final long expirationTime;

    @Inject
    public JwtProvider(Config config) {
        String secret = config.getString("jwt.secret");
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationTime = config.getLong("jwt.expiration");
    }

    public String generateJwt(Integer userId, String username) {
        return Jwts.builder()
            .subject(String.valueOf(userId))
            .claim("username", username)
            .issuedAt(new Date())
            .expiration(new Date(System.currentTimeMillis() + expirationTime))
            .signWith(key)
            .compact();
    }

    public Integer validateTokenAndGetUserId(String token) {
        try {
            String subject = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
            return Integer.parseInt(subject);
        } catch (Exception e) {
            return null;
        }
    }
}
