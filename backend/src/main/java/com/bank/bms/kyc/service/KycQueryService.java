package com.bank.bms.kyc.service;

import com.bank.bms.kyc.dto.request.SearchKycRequest;
import com.bank.bms.kyc.dto.response.PagedKycResponse;
import org.springframework.data.domain.Pageable;

public interface KycQueryService {

    PagedKycResponse search(SearchKycRequest request, Pageable pageable);
}
