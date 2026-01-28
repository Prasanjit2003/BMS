package com.bank.bms.fraud.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudAuditRepository extends JpaRepository<FraudAuditLog, Long> {

    List<FraudAuditLog> findByUserId(Long userId);

    List<FraudAuditLog> findByFraudCaseId(Long fraudCaseId);

    List<FraudAuditLog> findByPerformedBy(Long performedBy);
}
