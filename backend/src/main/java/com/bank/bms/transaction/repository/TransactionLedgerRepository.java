package com.bank.bms.transaction.repository;

import com.bank.bms.transaction.entity.TransactionLedger;
import com.bank.bms.transaction.enum_.TransactionDirection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionLedgerRepository
        extends JpaRepository<TransactionLedger, Long> {

    List<TransactionLedger> findByTransactionId(Long transactionId);

    List<TransactionLedger> findByAccountIdAndDirection(
            Long accountId,
            TransactionDirection direction
    );
}
