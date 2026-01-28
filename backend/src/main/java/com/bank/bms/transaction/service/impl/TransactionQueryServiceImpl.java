package com.bank.bms.transaction.service.impl;

import com.bank.bms.transaction.dto.request.SearchTransactionRequest;
import com.bank.bms.transaction.dto.response.PagedTransactionResponse;
import com.bank.bms.transaction.dto.response.TransactionResponse;
import com.bank.bms.transaction.entity.Transaction;
import com.bank.bms.transaction.repository.TransactionRepository;
import com.bank.bms.transaction.service.TransactionQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TransactionQueryServiceImpl implements TransactionQueryService {

    private final TransactionRepository transactionRepository;

    public TransactionQueryServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public PagedTransactionResponse search(SearchTransactionRequest request, Pageable pageable) {

        Page<Transaction> page = transactionRepository.findAll(pageable);

        return PagedTransactionResponse.builder()
                .transactions(page.getContent().stream()
                        .map(txn -> TransactionResponse.builder()
                                .transactionId(txn.getId())
                                .referenceNumber(txn.getReferenceNumber())
                                .fromAccountId(txn.getFromAccountId())
                                .toAccountId(txn.getToAccountId())
                                .amount(txn.getAmount())
                                .transactionType(txn.getTransactionType())
                                .status(txn.getStatus())
                                .build())
                        .toList())
                .page(pageable.getPageNumber())
                .size(pageable.getPageSize())
                .totalElements(page.getTotalElements())
                .build();
    }
}
