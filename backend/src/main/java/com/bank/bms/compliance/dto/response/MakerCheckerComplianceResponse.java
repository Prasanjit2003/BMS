package com.bank.bms.compliance.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MakerCheckerComplianceResponse {

    private Long totalActions;
    private Long overrideCount;
    private Long bypassCount;
}
