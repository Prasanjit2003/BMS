package com.bank.bms.fraud.dto.request;

import com.bank.bms.fraud.enum_.FraudType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateFraudCaseRequest {

    @NotNull
    private Long userId;

    @NotNull
    private FraudType fraudType;

    @NotBlank
    private String referenceId;

    @NotBlank
    private String reason;
}
