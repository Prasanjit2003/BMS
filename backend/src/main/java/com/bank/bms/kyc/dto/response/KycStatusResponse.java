package com.bank.bms.kyc.dto.response;

import com.bank.bms.kyc.enum_.KycStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KycStatusResponse {

    private Long userId;
    private KycStatus status;
}
