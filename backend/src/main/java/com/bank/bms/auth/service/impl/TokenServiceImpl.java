package com.bank.bms.auth.service.impl;

import com.bank.bms.auth.config.JwtConfig;
import com.bank.bms.auth.dto.response.TokenResponse;
import com.bank.bms.auth.entity.RefreshToken;
import com.bank.bms.auth.enum_.AuthRole;
import com.bank.bms.auth.enum_.TokenStatus;
import com.bank.bms.auth.enum_.TokenType;
import com.bank.bms.auth.repository.RefreshTokenRepository;
import com.bank.bms.auth.security.JwtTokenProvider;
import com.bank.bms.auth.service.TokenService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TokenServiceImpl implements TokenService {

    private final JwtTokenProvider jwt;
    private final JwtConfig config;
    private final RefreshTokenRepository repo;

    public TokenServiceImpl(JwtTokenProvider jwt,
                            JwtConfig config,
                            RefreshTokenRepository repo) {
        this.jwt = jwt;
        this.config = config;
        this.repo = repo;
    }

    @Override
    public TokenResponse generateTokens(Long userId, String email, AuthRole role) {

        String access = jwt.generateToken(
                userId, email, role, TokenType.ACCESS, config.accessExpiry);

        String refresh = jwt.generateToken(
                userId, email, role, TokenType.REFRESH, config.refreshExpiry);

        repo.save(RefreshToken.builder()
                .userId(userId)
                .token(refresh)
                .status(TokenStatus.ACTIVE)
                .expiry(LocalDateTime.now().plusMinutes(config.refreshExpiry))
                .build());

        return new TokenResponse(access, refresh);
    }

    @Override
    public void revokeRefreshToken(String token) {
        repo.findByToken(token).ifPresent(rt -> {
            rt.setStatus(TokenStatus.REVOKED);
            repo.save(rt);
        });
    }
}
