package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateFraudCaseRequest {

    @NotNull
    private Long fraudCaseId;

    @NotNull
    private FraudStatus status;

    private String remarks;
}
