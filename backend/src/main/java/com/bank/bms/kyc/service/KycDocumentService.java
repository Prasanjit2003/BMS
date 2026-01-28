package com.bank.bms.kyc.service;

import com.bank.bms.kyc.dto.request.UploadKycDocumentRequest;
import com.bank.bms.kyc.dto.response.KycDocumentResponse;

import java.util.List;

public interface KycDocumentService {

    KycDocumentResponse upload(Long userId, UploadKycDocumentRequest request);

    List<KycDocumentResponse> getActiveDocuments(Long userId);
}
