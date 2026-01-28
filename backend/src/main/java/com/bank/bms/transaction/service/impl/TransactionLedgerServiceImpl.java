package com.bank.bms.transaction.service.impl;

import com.bank.bms.transaction.entity.Transaction;
import com.bank.bms.transaction.entity.TransactionLedger;
import com.bank.bms.transaction.enum_.TransactionDirection;
import com.bank.bms.transaction.repository.TransactionLedgerRepository;
import com.bank.bms.transaction.service.TransactionLedgerService;
import org.springframework.stereotype.Service;

@Service
public class TransactionLedgerServiceImpl implements TransactionLedgerService {

    private final TransactionLedgerRepository ledgerRepository;

    public TransactionLedgerServiceImpl(TransactionLedgerRepository ledgerRepository) {
        this.ledgerRepository = ledgerRepository;
    }

    @Override
    public void postLedgerEntries(Transaction transaction) {

        ledgerRepository.save(
                TransactionLedger.builder()
                        .transactionId(transaction.getId())
                        .accountId(transaction.getFromAccountId())
                        .direction(TransactionDirection.DEBIT)
                        .amount(transaction.getAmount())
                        .build()
        );

        ledgerRepository.save(
                TransactionLedger.builder()
                        .transactionId(transaction.getId())
                        .accountId(transaction.getToAccountId())
                        .direction(TransactionDirection.CREDIT)
                        .amount(transaction.getAmount())
                        .build()
        );
    }
}
