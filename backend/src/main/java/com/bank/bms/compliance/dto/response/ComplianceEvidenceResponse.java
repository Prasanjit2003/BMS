package com.bank.bms.compliance.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceEvidenceResponse {

    private String evidenceType;
    private String referenceId;
    private String sourceModule;
    private LocalDateTime capturedAt;
}
