package com.bank.bms.transaction.service;

public interface TransactionApprovalService {

    void approve(Long transactionId, String approvedBy);

    void reject(Long transactionId, String rejectedBy);
}
