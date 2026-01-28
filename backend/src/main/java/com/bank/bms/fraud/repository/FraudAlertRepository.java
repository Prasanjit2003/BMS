package com.bank.bms.fraud.repository;

import com.bank.bms.fraud.entity.FraudAlert;
import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.enum_.FraudType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {

    List<FraudAlert> findByUserId(Long userId);

    List<FraudAlert> findByFraudType(FraudType fraudType);

    List<FraudAlert> findBySeverity(FraudSeverity severity);

    List<FraudAlert> findByUserIdAndFraudType(Long userId, FraudType fraudType);

    List<FraudAlert> findByTriggeredAtBetween(LocalDateTime from, LocalDateTime to);

    boolean existsByUserIdAndSeverity(Long userId, FraudSeverity severity);
}
