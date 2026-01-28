package com.bank.bms.kyc.dto.request;

import com.bank.bms.kyc.enum_.KycVerificationLevel;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VerifyKycRequest {

    @NotNull
    private KycVerificationLevel verificationLevel;
}
