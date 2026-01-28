package com.bank.bms.kyc.dto.request;

import com.bank.bms.kyc.enum_.KycDocumentType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UploadKycDocumentRequest {

    @NotNull
    private KycDocumentType documentType;

    @NotNull
    private String documentUrl;
}
