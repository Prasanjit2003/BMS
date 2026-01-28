package com.bank.bms.compliance.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceEvidenceRequest {

    private String transactionId;
    private String loanId;
    private Long userId;
}
