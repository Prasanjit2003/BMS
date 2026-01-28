package com.bank.bms.account.service;

public interface AccountApprovalService {

    void approve(Long accountId, String approvedBy);

    void reject(Long accountId, String rejectedBy);
}
