package com.bank.bms.kyc.repository;

import com.bank.bms.kyc.entity.KycCase;
import com.bank.bms.kyc.enum_.KycStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KycCaseRepository extends JpaRepository<KycCase, Long> {

    Optional<KycCase> findByUserId(Long userId);

    Page<KycCase> findByStatus(KycStatus status, Pageable pageable);
}
