package com.bank.bms.auth.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JwtConfig {

    @Value("${security.jwt.secret}")
    public String secret;

    @Value("${security.jwt.access-token-expiry}")
    public long accessExpiry;

    @Value("${security.jwt.refresh-token-expiry}")
    public long refreshExpiry;
}
