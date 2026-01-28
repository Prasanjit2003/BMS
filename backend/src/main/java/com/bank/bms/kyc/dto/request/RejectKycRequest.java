package com.bank.bms.kyc.dto.request;

import com.bank.bms.kyc.enum_.KycRejectionReason;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RejectKycRequest {

    @NotNull
    private KycRejectionReason reason;
}
