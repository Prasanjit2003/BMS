package com.bank.bms.compliance.entity;

import com.bank.bms.compliance.enum_.ComplianceRiskLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_scorecards")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceScorecard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String entityType;

    private Long entityId;

    private Double score;

    @Enumerated(EnumType.STRING)
    private ComplianceRiskLevel riskLevel;

    private LocalDateTime calculatedAt;
}
