package com.bank.bms.fraud.entity;

import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.enum_.FraudType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_alerts",
       indexes = {
           @Index(name = "idx_fraud_alert_user", columnList = "user_id"),
           @Index(name = "idx_fraud_alert_type", columnList = "fraud_type"),
           @Index(name = "idx_fraud_alert_created", columnList = "created_at")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAlert {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "fraud_type", nullable = false, length = 50)
    private FraudType fraudType;

    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 20)
    private FraudSeverity severity;

    @Column(name = "reference_id", length = 100)
    private String referenceId; // txnId / loanId / loginSessionId

    @Column(name = "description", nullable = false, length = 500)
    private String description;

    @Column(name = "triggered_at", nullable = false)
    private LocalDateTime triggeredAt;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
