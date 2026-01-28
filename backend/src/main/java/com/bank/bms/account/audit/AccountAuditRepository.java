package com.bank.bms.account.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountAuditRepository extends JpaRepository<AccountAuditLog, Long> {

    List<AccountAuditLog> findByAccountIdOrderByCreatedAtDesc(Long accountId);
}
