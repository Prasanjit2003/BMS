package com.bank.bms.auth.service;

import com.bank.bms.auth.dto.response.TokenResponse;
import com.bank.bms.auth.enum_.AuthRole;

public interface TokenService {

    TokenResponse generateTokens(Long userId, String email, AuthRole role);

    void revokeRefreshToken(String token);
}
