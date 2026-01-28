package com.bank.bms.loan.service;

import com.bank.bms.loan.dto.request.SearchLoanRequest;
import com.bank.bms.loan.dto.response.PagedLoanResponse;
import org.springframework.data.domain.Pageable;

public interface LoanQueryService {

    PagedLoanResponse search(SearchLoanRequest request, Pageable pageable);
}
