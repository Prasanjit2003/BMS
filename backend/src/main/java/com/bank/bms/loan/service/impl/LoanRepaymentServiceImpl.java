package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.entity.LoanRepayment;
import com.bank.bms.loan.enum_.LoanRepaymentStatus;
import com.bank.bms.loan.repository.LoanRepaymentRepository;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanRepaymentService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class LoanRepaymentServiceImpl implements LoanRepaymentService {

    private final LoanRepository loanRepository;
    private final LoanRepaymentRepository repaymentRepository;

    public LoanRepaymentServiceImpl(
            LoanRepository loanRepository,
            LoanRepaymentRepository repaymentRepository
    ) {
        this.loanRepository = loanRepository;
        this.repaymentRepository = repaymentRepository;
    }

    @Override
    public void repay(Long loanId, Long emiScheduleId, BigDecimal amount) {

        Loan loan = loanRepository.findById(loanId).orElseThrow();
        loan.setOutstandingAmount(loan.getOutstandingAmount().subtract(amount));
        loanRepository.save(loan);

        repaymentRepository.save(
                LoanRepayment.builder()
                        .loanId(loanId)
                        .emiScheduleId(emiScheduleId)
                        .amountPaid(amount)
                        .status(LoanRepaymentStatus.PAID)
                        .build()
        );
    }
}
