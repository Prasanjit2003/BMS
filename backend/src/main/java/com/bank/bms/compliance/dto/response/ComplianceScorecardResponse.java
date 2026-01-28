package com.bank.bms.compliance.dto.response;

import com.bank.bms.compliance.enum_.ComplianceRiskLevel;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplianceScorecardResponse {

    private String entityType;
    private Long entityId;
    private Double score;
    private ComplianceRiskLevel riskLevel;
}
