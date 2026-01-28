package com.bank.bms.fraud.entity;

import com.bank.bms.fraud.enum_.FraudActionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_action_history",
       indexes = {
           @Index(name = "idx_fraud_action_case", columnList = "fraud_case_id")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudActionHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fraud_case_id", nullable = false)
    private Long fraudCaseId;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 50)
    private FraudActionType actionType;

    @Column(name = "performed_by", nullable = false)
    private Long performedBy;

    @Column(name = "remarks", length = 500)
    private String remarks;

    @Column(name = "performed_at", nullable = false)
    private LocalDateTime performedAt;
}
