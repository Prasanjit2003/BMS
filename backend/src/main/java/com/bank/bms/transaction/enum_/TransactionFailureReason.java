package com.bank.bms.transaction.enum_;

public enum TransactionFailureReason {
    INSUFFICIENT_BALANCE,
    INVALID_ACCOUNT,
    ACCOUNT_BLOCKED,
    FRAUD_SUSPECTED,
    LIMIT_EXCEEDED,
    SYSTEM_ERROR
}
