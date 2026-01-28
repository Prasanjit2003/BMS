package com.bank.bms.transaction.audit;

public interface TransactionAuditService {

    void log(Long transactionId, String action, String actor);
}
