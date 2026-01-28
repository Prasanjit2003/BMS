package com.bank.bms.loan.repository;

import com.bank.bms.loan.entity.LoanApproval;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanApprovalRepository extends JpaRepository<LoanApproval, Long> {

    List<LoanApproval> findByLoanIdOrderByActionAtDesc(Long loanId);
}
