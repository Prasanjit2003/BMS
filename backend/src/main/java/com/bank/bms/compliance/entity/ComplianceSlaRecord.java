package com.bank.bms.compliance.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "compliance_sla_records")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceSlaRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String processName;

    private Long referenceId;

    private LocalDateTime startedAt;

    private LocalDateTime completedAt;

    private Long slaDurationMinutes;

    private Boolean breached;
}
