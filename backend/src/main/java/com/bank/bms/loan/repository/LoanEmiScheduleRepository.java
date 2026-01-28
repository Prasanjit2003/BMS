package com.bank.bms.loan.repository;

import com.bank.bms.loan.entity.LoanEmiSchedule;
import com.bank.bms.loan.enum_.LoanRepaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanEmiScheduleRepository extends JpaRepository<LoanEmiSchedule, Long> {

    List<LoanEmiSchedule> findByLoanIdOrderByEmiNumber(Long loanId);

    List<LoanEmiSchedule> findByLoanIdAndStatus(Long loanId, LoanRepaymentStatus status);
}
