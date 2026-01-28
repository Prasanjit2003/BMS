package com.bank.bms.transaction.service.impl;

import com.bank.bms.transaction.entity.Transaction;
import com.bank.bms.transaction.enum_.TransactionStatus;
import com.bank.bms.transaction.repository.TransactionRepository;
import com.bank.bms.transaction.service.TransactionValidationService;
import org.springframework.stereotype.Service;

@Service
public class TransactionValidationServiceImpl implements TransactionValidationService {

    private final TransactionRepository transactionRepository;

    public TransactionValidationServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public void validate(Transaction transaction) {
        transaction.setStatus(TransactionStatus.VALIDATED);
        transactionRepository.save(transaction);
    }
}
