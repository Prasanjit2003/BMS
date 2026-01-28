package com.bank.bms.transaction.audit;

import org.springframework.stereotype.Service;

@Service
public class TransactionAuditServiceImpl implements TransactionAuditService {

    private final TransactionAuditRepository transactionAuditRepository;

    public TransactionAuditServiceImpl(TransactionAuditRepository transactionAuditRepository) {
        this.transactionAuditRepository = transactionAuditRepository;
    }

    @Override
    public void log(Long transactionId, String action, String actor) {
        transactionAuditRepository.save(
                TransactionAuditLog.builder()
                        .transactionId(transactionId)
                        .action(action)
                        .actor(actor)
                        .build()
        );
    }
}
