package com.bank.bms.fraud.entity;

import com.bank.bms.fraud.enum_.FraudCaseOutcome;
import com.bank.bms.fraud.enum_.FraudStatus;
import com.bank.bms.fraud.enum_.FraudType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_cases",
       indexes = {
           @Index(name = "idx_fraud_case_user", columnList = "user_id"),
           @Index(name = "idx_fraud_case_status", columnList = "status")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudCase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "case_reference", nullable = false, unique = true, length = 100)
    private String caseReference;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "fraud_type", nullable = false, length = 50)
    private FraudType fraudType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private FraudStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "outcome", length = 30)
    private FraudCaseOutcome outcome;

    @Column(name = "assigned_employee_id")
    private Long assignedEmployeeId;

    @Column(name = "remarks", length = 1000)
    private String remarks;

    @Column(name = "opened_at", nullable = false)
    private LocalDateTime openedAt;

    @Column(name = "closed_at")
    private LocalDateTime closedAt;
}
