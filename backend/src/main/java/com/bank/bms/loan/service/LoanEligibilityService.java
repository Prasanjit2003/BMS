package com.bank.bms.loan.service;

import com.bank.bms.loan.entity.Loan;

public interface LoanEligibilityService {

    void checkEligibility(Loan loan);
}
