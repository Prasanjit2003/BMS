package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudActionType;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TakeFraudActionRequest {

    @NotNull
    private Long fraudCaseId;

    @NotNull
    private FraudActionType actionType;

    private String remarks;
}
