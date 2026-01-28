package com.bank.bms.fraud.repository;

import com.bank.bms.fraud.entity.FraudActionHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudActionHistoryRepository extends JpaRepository<FraudActionHistory, Long> {

    List<FraudActionHistory> findByFraudCaseId(Long fraudCaseId);

    List<FraudActionHistory> findByPerformedBy(Long performedBy);
}
