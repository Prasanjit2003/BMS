package com.bank.bms.kyc.dto.request;

import com.bank.bms.kyc.enum_.KycStatus;
import lombok.Data;

@Data
public class SearchKycRequest {

    private KycStatus status;
}
