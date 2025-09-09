package com.example.util;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final long EXPIRATION_TIME = 1000 * 60 * 60; // 1 hour
    private final String SECRET_KEY = "Sailu@143Sailu@143Sailu@143Sailu@143";
    private final SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    // ✅ Generate Token
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    // ✅ Extract Username
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }

    // ✅ Validate Token
    public boolean validateToken(String token, String username,UserDetails userDetails) {
       // return username.equals(extractUsername(token)) && !isTokenExpired(token);
       return username.equals(userDetails.getUsername())&& !isTokenExpired(token);
    
    }

    // ✅ Check Expiry
    private boolean isTokenExpired(String token) {
        return extractClaims(token).getExpiration().before(new Date());
    }

    // ✅ Extract All Claims (Fixed)
    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()                  // must call build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
