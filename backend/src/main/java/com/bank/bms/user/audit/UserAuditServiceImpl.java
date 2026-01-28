package com.bank.bms.user.audit;

import org.springframework.stereotype.Service;

@Service
public class UserAuditServiceImpl implements UserAuditService {

    private final UserAuditRepository repository;

    public UserAuditServiceImpl(UserAuditRepository repository) {
        this.repository = repository;
    }

    @Override
    public void log(Long userId, String action, String actor) {
        repository.save(UserAuditLog.builder()
                .userId(userId)
                .action(action)
                .actor(actor)
                .build());
    }
}
