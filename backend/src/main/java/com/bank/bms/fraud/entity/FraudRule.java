package com.bank.bms.fraud.entity;

import com.bank.bms.fraud.enum_.FraudRuleType;
import com.bank.bms.fraud.enum_.FraudSeverity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_rules",
       indexes = {
           @Index(name = "idx_fraud_rule_type", columnList = "rule_type"),
           @Index(name = "idx_fraud_rule_active", columnList = "active")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rule_name", nullable = false, unique = true, length = 100)
    private String ruleName;

    @Enumerated(EnumType.STRING)
    @Column(name = "rule_type", nullable = false, length = 50)
    private FraudRuleType ruleType;

    @Column(name = "rule_expression", nullable = false, length = 1000)
    private String ruleExpression;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 20)
    private FraudSeverity severity;

    @Column(name = "active", nullable = false)
    private boolean active;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
