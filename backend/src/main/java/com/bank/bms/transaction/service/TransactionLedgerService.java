package com.bank.bms.transaction.service;

import com.bank.bms.transaction.entity.Transaction;

public interface TransactionLedgerService {

    void postLedgerEntries(Transaction transaction);
}
