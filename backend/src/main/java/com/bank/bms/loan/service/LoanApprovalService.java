package com.bank.bms.loan.service;

public interface LoanApprovalService {

    void approve(Long loanId, String approvedBy);

    void reject(Long loanId, String rejectedBy);
}
