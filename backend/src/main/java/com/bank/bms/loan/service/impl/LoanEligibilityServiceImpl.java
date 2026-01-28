package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.repository.LoanRepository;
import com.bank.bms.loan.service.LoanEligibilityService;
import org.springframework.stereotype.Service;

@Service
public class LoanEligibilityServiceImpl implements LoanEligibilityService {

    private final LoanRepository loanRepository;

    public LoanEligibilityServiceImpl(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @Override
    public void checkEligibility(Loan loan) {
        loan.setStatus(LoanStatus.UNDER_REVIEW);
        loanRepository.save(loan);
    }
}
