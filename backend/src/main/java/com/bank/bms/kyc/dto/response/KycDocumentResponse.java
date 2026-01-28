package com.bank.bms.kyc.dto.response;

import com.bank.bms.kyc.enum_.KycDocumentType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class KycDocumentResponse {

    private Long documentId;
    private KycDocumentType documentType;
    private String documentUrl;
    private boolean active;
}
