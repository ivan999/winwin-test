package com.example.auth_api.jwt;

import com.example.auth_api.dto.UserDTO;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Slf4j
@Component
public class JwtTokenUtils {

    private final SecretKey secretKey;

    private final long expiration;

    public JwtTokenUtils(
            @Value("${jwt.secret}")
            String secretKey,
            @Value("${jwt.expiration}")
            long expiration
    ) {
        this.secretKey = Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }

    public String generateToken(UserDTO userDTO) {

        final Map<String, String> claims = Map.of();

        final Date issuredDate = new Date();
        final Date expiredDate = new Date(issuredDate.getTime() + expiration);

        return Jwts.builder()
                .claims(claims)
                .subject(userDTO.getEmail())
                .issuedAt(issuredDate)
                .expiration(expiredDate)
                .signWith(secretKey, Jwts.SIG.HS256)
                .compact();
    }

    public String getEmail(String token) {
        return getClaims(token).getSubject();
    }

    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

}