package com.bank.bms.transaction.service.impl;

import com.bank.bms.transaction.audit.TransactionAuditService;
import com.bank.bms.transaction.dto.request.CreateTransactionRequest;
import com.bank.bms.transaction.dto.response.TransactionResponse;
import com.bank.bms.transaction.dto.response.TransactionStatusResponse;
import com.bank.bms.transaction.entity.Transaction;
import com.bank.bms.transaction.enum_.TransactionStatus;
import com.bank.bms.transaction.event.TransactionEventProducer;
import com.bank.bms.transaction.event.TransactionEventType;
import com.bank.bms.transaction.repository.TransactionRepository;
import com.bank.bms.transaction.service.TransactionLedgerService;
import com.bank.bms.transaction.service.TransactionService;
import com.bank.bms.transaction.service.TransactionValidationService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionValidationService validationService;
    private final TransactionLedgerService ledgerService;
    private final TransactionEventProducer eventProducer;
    private final TransactionAuditService auditService;

    public TransactionServiceImpl(
            TransactionRepository transactionRepository,
            TransactionValidationService validationService,
            TransactionLedgerService ledgerService,
            TransactionEventProducer eventProducer,
            TransactionAuditService auditService
    ) {
        this.transactionRepository = transactionRepository;
        this.validationService = validationService;
        this.ledgerService = ledgerService;
        this.eventProducer = eventProducer;
        this.auditService = auditService;
    }

    @Override
    public TransactionResponse initiate(CreateTransactionRequest request) {

        Transaction transaction = transactionRepository.save(
                Transaction.builder()
                        .referenceNumber(UUID.randomUUID().toString())
                        .fromAccountId(request.getFromAccountId())
                        .toAccountId(request.getToAccountId())
                        .amount(request.getAmount())
                        .transactionType(request.getTransactionType())
                        .approvalRequired(false)
                        .status(TransactionStatus.INITIATED)
                        .build()
        );

        eventProducer.publish(
                TransactionEventType.TXN_INITIATED,
                transaction.getId(),
                transaction.getReferenceNumber(),
                transaction.getFromAccountId(),
                transaction.getToAccountId()
        );

        validationService.validate(transaction);

        ledgerService.postLedgerEntries(transaction);

        transaction.setStatus(TransactionStatus.SUCCESS);
        transactionRepository.save(transaction);

        auditService.log(transaction.getId(), "TXN_SUCCESS", "SYSTEM");

        eventProducer.publish(
                TransactionEventType.TXN_SUCCESS,
                transaction.getId(),
                transaction.getReferenceNumber(),
                transaction.getFromAccountId(),
                transaction.getToAccountId()
        );

        return TransactionResponse.builder()
                .transactionId(transaction.getId())
                .referenceNumber(transaction.getReferenceNumber())
                .fromAccountId(transaction.getFromAccountId())
                .toAccountId(transaction.getToAccountId())
                .amount(transaction.getAmount())
                .transactionType(transaction.getTransactionType())
                .status(transaction.getStatus())
                .build();
    }

    @Override
    public TransactionStatusResponse getStatus(String referenceNumber) {

        Transaction txn = transactionRepository.findByReferenceNumber(referenceNumber).orElseThrow();

        return TransactionStatusResponse.builder()
                .referenceNumber(referenceNumber)
                .status(txn.getStatus())
                .build();
    }
}
