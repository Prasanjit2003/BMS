package com.bank.bms.compliance.entity;

import com.bank.bms.compliance.enum_.ComplianceModuleType;
import com.bank.bms.compliance.enum_.ComplianceSeverity;
import com.bank.bms.compliance.enum_.ComplianceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_records")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceModuleType moduleType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceSeverity severity;

    @Column(nullable = false)
    private String referenceId;

    @Column(nullable = false)
    private String ruleCode;

    @Column(length = 1000)
    private String description;

    @Column(name = "detected_at", nullable = false)
    private LocalDateTime detectedAt;

}
