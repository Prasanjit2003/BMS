package com.bank.bms.transaction.service.impl;

import com.bank.bms.transaction.entity.Transaction;
import com.bank.bms.transaction.entity.TransactionApproval;
import com.bank.bms.transaction.enum_.TransactionStatus;
import com.bank.bms.transaction.repository.TransactionApprovalRepository;
import com.bank.bms.transaction.repository.TransactionRepository;
import com.bank.bms.transaction.service.TransactionApprovalService;
import org.springframework.stereotype.Service;

@Service
public class TransactionApprovalServiceImpl implements TransactionApprovalService {

    private final TransactionRepository transactionRepository;
    private final TransactionApprovalRepository approvalRepository;

    public TransactionApprovalServiceImpl(
            TransactionRepository transactionRepository,
            TransactionApprovalRepository approvalRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.approvalRepository = approvalRepository;
    }

    @Override
    public void approve(Long transactionId, String approvedBy) {

        Transaction txn = transactionRepository.findById(transactionId).orElseThrow();
        txn.setStatus(TransactionStatus.SUCCESS);
        transactionRepository.save(txn);

        approvalRepository.save(
                TransactionApproval.builder()
                        .transactionId(transactionId)
                        .status(TransactionStatus.SUCCESS)
                        .approvedBy(approvedBy)
                        .build()
        );
    }

    @Override
    public void reject(Long transactionId, String rejectedBy) {

        Transaction txn = transactionRepository.findById(transactionId).orElseThrow();
        txn.setStatus(TransactionStatus.FAILED);
        transactionRepository.save(txn);

        approvalRepository.save(
                TransactionApproval.builder()
                        .transactionId(transactionId)
                        .status(TransactionStatus.FAILED)
                        .approvedBy(rejectedBy)
                        .build()
        );
    }
}
