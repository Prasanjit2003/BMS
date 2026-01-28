package com.bank.bms.transaction.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionAuditRepository
        extends JpaRepository<TransactionAuditLog, Long> {

    List<TransactionAuditLog> findByTransactionIdOrderByCreatedAtDesc(Long transactionId);
}
