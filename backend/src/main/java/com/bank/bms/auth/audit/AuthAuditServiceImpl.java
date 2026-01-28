package com.bank.bms.auth.audit;

import org.springframework.stereotype.Service;

@Service
public class AuthAuditServiceImpl implements AuthAuditService {

    private final AuthAuditRepository repository;

    public AuthAuditServiceImpl(AuthAuditRepository repository) {
        this.repository = repository;
    }

    @Override
    public void log(Long userId,
            String action,
            String description,
            String ipAddress,
            String userAgent) {
        repository.save(AuthAuditLog.builder()
                .userId(userId)
                .action(action)
                .description(description)
                .ipAddress(ipAddress)
                .build());
    }
}
