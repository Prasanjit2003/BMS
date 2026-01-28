package com.bank.bms.user.audit;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAuditRepository extends JpaRepository<UserAuditLog, Long> {
}
