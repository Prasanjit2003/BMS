package com.bank.bms.auth.security;

import com.bank.bms.auth.config.JwtConfig;
import com.bank.bms.auth.enum_.AuthRole;
import com.bank.bms.auth.enum_.TokenType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.Map;

@Component
public class JwtTokenProvider {

    private final JwtConfig config;

    public JwtTokenProvider(JwtConfig config) {
        this.config = config;
    }

    public String generateToken(Long userId,
                                String email,
                                AuthRole role,
                                TokenType type,
                                long expiry) {

        return Jwts.builder()
                .setSubject(email)
                .addClaims(Map.of(
                        "userId", userId,
                        "role", role.name(),          // 🔑 RBAC source
                        "tokenType", type.name(),
                        "issuer", "BMS"
                ))
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expiry))
                .signWith(SignatureAlgorithm.HS256, config.secret)
                .compact();
    }

    public Claims validateAndGetClaims(String token) {
        return Jwts.parser()
                .setSigningKey(config.secret)
                .parseClaimsJws(token)
                .getBody();
    }
}
