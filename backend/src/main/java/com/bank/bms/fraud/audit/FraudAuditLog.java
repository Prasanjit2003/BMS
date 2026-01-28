package com.bank.bms.fraud.audit;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_audit_logs",
       indexes = {
           @Index(name = "idx_fraud_audit_user", columnList = "user_id"),
           @Index(name = "idx_fraud_audit_case", columnList = "fraud_case_id"),
           @Index(name = "idx_fraud_audit_action", columnList = "action"),
           @Index(name = "idx_fraud_audit_time", columnList = "created_at")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fraud_case_id")
    private Long fraudCaseId;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "action", nullable = false, length = 100)
    private String action;

    @Column(name = "performed_by", nullable = false)
    private Long performedBy;

    @Column(name = "remarks", length = 1000)
    private String remarks;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
