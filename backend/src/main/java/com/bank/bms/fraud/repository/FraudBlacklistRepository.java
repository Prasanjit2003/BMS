package com.bank.bms.fraud.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.bms.fraud.entity.FraudBlacklist;

public interface FraudBlacklistRepository extends JpaRepository<FraudBlacklist, Long> {

    Optional<FraudBlacklist> findByBlacklistValueAndActiveTrue(String blacklistValue);

    boolean existsByBlacklistValueAndActiveTrue(String blacklistValue);

    List<FraudBlacklist> findByActiveTrue();
}
