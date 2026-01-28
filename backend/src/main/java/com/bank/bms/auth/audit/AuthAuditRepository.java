package com.bank.bms.auth.audit;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthAuditRepository extends JpaRepository<AuthAuditLog, Long> {
}
