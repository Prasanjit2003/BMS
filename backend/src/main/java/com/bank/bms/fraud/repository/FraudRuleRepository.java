package com.bank.bms.fraud.repository;

import com.bank.bms.fraud.entity.FraudRule;
import com.bank.bms.fraud.enum_.FraudRuleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FraudRuleRepository extends JpaRepository<FraudRule, Long> {

    Optional<FraudRule> findByRuleName(String ruleName);

    List<FraudRule> findByActiveTrue();

    List<FraudRule> findByRuleTypeAndActiveTrue(FraudRuleType ruleType);

    boolean existsByRuleName(String ruleName);
}
