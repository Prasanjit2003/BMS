package com.bank.bms.kyc.service;

import com.bank.bms.kyc.dto.request.RejectKycRequest;
import com.bank.bms.kyc.dto.request.VerifyKycRequest;

public interface KycVerificationService {

    void verify(Long userId, VerifyKycRequest request, String actor);

    void reject(Long userId, RejectKycRequest request, String actor);
}
