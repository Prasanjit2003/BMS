package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanDisbursementService;
import org.springframework.stereotype.Service;

@Service
public class LoanDisbursementServiceImpl implements LoanDisbursementService {

    private final LoanRepository loanRepository;

    public LoanDisbursementServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public void disburse(Long loanId) {

        Loan loan = loanRepository.findById(loanId).orElseThrow();
        loan.setStatus(LoanStatus.DISBURSED);
        loanRepository.save(loan);
    }
}
