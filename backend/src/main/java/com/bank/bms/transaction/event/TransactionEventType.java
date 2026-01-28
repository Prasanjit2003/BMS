package com.bank.bms.transaction.event;

public enum TransactionEventType {
    TXN_INITIATED,
    TXN_VALIDATED,
    TXN_PENDING,
    TXN_SUCCESS,
    TXN_FAILED,
    TXN_REVERSED,
    TXN_CANCELLED,
    TXN_FLAGGED
}
