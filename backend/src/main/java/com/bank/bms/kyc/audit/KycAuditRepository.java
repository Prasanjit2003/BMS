package com.bank.bms.kyc.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KycAuditRepository extends JpaRepository<KycAuditLog, Long> {

    List<KycAuditLog> findByKycCaseIdOrderByCreatedAtDesc(Long kycCaseId);
}
