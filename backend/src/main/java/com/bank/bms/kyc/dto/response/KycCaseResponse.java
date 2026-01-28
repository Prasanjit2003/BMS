package com.bank.bms.kyc.dto.response;

import com.bank.bms.kyc.enum_.KycStatus;
import com.bank.bms.kyc.enum_.KycVerificationLevel;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class KycCaseResponse {

    private Long kycCaseId;
    private Long userId;
    private KycStatus status;
    private KycVerificationLevel verificationLevel;
    private LocalDate expiryDate;
}
