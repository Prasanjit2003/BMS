package com.bank.bms.kyc.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ReKycRequest {

    @NotBlank
    private String comment;
}
