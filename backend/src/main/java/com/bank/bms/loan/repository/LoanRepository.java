package com.bank.bms.loan.repository;

import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.enum_.LoanType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    Optional<Loan> findByLoanNumber(String loanNumber);

    List<Loan> findByUserId(Long userId);

    Page<Loan> findByStatus(LoanStatus status, Pageable pageable);

    Page<Loan> findByLoanType(LoanType loanType, Pageable pageable);
}
