package com.bank.bms.compliance.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PolicyComplianceResponse {

    private Long totalPoliciesChecked;
    private Long violations;
}
