package com.bank.bms.kyc.service;

import com.bank.bms.kyc.dto.request.UploadKycDocumentRequest;
import com.bank.bms.kyc.dto.response.KycCaseResponse;
import com.bank.bms.kyc.dto.response.KycStatusResponse;

public interface KycCaseService {

    KycStatusResponse submitKyc(Long userId, UploadKycDocumentRequest request);

    KycCaseResponse getKycCase(Long userId);
}
