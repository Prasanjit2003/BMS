package com.bank.bms.fraud.repository;

import com.bank.bms.fraud.entity.FraudRiskProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FraudRiskProfileRepository extends JpaRepository<FraudRiskProfile, Long> {

    Optional<FraudRiskProfile> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
