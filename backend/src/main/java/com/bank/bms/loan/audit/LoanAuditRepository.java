package com.bank.bms.loan.audit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanAuditRepository extends JpaRepository<LoanAuditLog, Long> {

    List<LoanAuditLog> findByLoanIdOrderByCreatedAtDesc(Long loanId);
}
