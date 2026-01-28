package com.bank.bms.kyc.repository;

import com.bank.bms.kyc.entity.KycVerificationHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KycVerificationHistoryRepository
        extends JpaRepository<KycVerificationHistory, Long> {

    List<KycVerificationHistory> findByKycCaseIdOrderByVerifiedAtDesc(Long kycCaseId);
}
