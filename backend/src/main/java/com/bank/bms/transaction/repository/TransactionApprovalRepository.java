package com.bank.bms.transaction.repository;

import com.bank.bms.transaction.entity.TransactionApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionApprovalRepository
        extends JpaRepository<TransactionApproval, Long> {

    Optional<TransactionApproval> findByTransactionId(Long transactionId);
}
