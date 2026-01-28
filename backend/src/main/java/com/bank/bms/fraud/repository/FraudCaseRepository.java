package com.bank.bms.fraud.repository;

import com.bank.bms.fraud.entity.FraudCase;
import com.bank.bms.fraud.enum_.FraudStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FraudCaseRepository extends JpaRepository<FraudCase, Long> {

    Optional<FraudCase> findByCaseReference(String caseReference);

    List<FraudCase> findByUserId(Long userId);

    List<FraudCase> findByStatus(FraudStatus status);

    List<FraudCase> findByAssignedEmployeeId(Long employeeId);

    boolean existsByUserIdAndStatus(Long userId, FraudStatus status);
}
