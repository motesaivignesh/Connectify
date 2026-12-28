package com.connectify.connectify.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private long expirationTime;

    private SecretKey getSigningKey() {

        byte[] keyBytes = Decoders.BASE64.decode(secretKey);

        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(
                    System.currentTimeMillis() + expirationTime
                ))
                .signWith(getSigningKey(), Jwts.SIG.HS256)
                .compact();
    }
    private Claims extractAllClaims(String token) {

    return Jwts.parser()
            .verifyWith(getSigningKey())
            .build()
            .parseSignedClaims(token)
            .getPayload();
}
    public String extractEmail(String token) {

    return extractAllClaims(token).getSubject();
}
    public Date extractExpiration(String token) {

    return extractAllClaims(token).getExpiration();
}
    public boolean isTokenValid(String token, String email) {

    try {
        Claims claims = extractAllClaims(token);

        return email.equals(claims.getSubject())
                && claims.getExpiration() != null
                && claims.getExpiration().after(new Date());

    } catch (JwtException | IllegalArgumentException e) {
        return false;
    }
}
}