package com.bank.bms.loan.service;

import com.bank.bms.loan.dto.request.ApplyLoanRequest;
import com.bank.bms.loan.dto.response.LoanResponse;
import com.bank.bms.loan.dto.response.LoanStatusResponse;

public interface LoanService {

    LoanResponse apply(ApplyLoanRequest request);

    LoanStatusResponse getStatus(String loanNumber);
}
