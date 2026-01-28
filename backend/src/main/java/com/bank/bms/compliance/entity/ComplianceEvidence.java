package com.bank.bms.compliance.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_evidence")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceEvidence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long complianceRecordId;

    @Column(nullable = false)
    private String evidenceType;

    @Column(nullable = false)
    private String referenceId;

    @Column(nullable = false)
    private String sourceModule;

    @Column(nullable = false)
    private LocalDateTime capturedAt;
}
