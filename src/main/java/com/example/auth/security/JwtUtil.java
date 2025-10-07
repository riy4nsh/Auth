package com.example.auth.security;

import io.jsonwebtoken.*;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {

    private final String secret = "mysecretkey";
    private final long expiration = 1000 * 60 * 60; // 1 hour

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username) // token ka subject = username
                .setIssuedAt(new Date()) // kab banaya gaya
                .setExpiration(new Date(System.currentTimeMillis() + expiration)) // expiry time
                .signWith(SignatureAlgorithm.HS256, secret) // kaunse algorithm se sign kiya
                .compact(); // token generate karna
    }

    public String extractUsername(String token) {
        return Jwts.parser()
                .setSigningKey(secret)
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}
