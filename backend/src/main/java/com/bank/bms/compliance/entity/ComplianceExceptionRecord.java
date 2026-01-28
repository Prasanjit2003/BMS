package com.bank.bms.compliance.entity;

import com.bank.bms.compliance.enum_.ComplianceActionType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_exceptions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceExceptionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long complianceRecordId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ComplianceActionType actionType;

    @Column(nullable = false)
    private Long performedBy;

    @Column(length = 1000)
    private String justification;

    @Column(nullable = false)
    private LocalDateTime performedAt;
}
