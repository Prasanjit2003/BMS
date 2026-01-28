package com.bank.bms.transaction.service;

import com.bank.bms.transaction.entity.Transaction;

public interface TransactionValidationService {

    void validate(Transaction transaction);
}
