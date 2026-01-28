package com.bank.bms.loan.service;

import com.bank.bms.loan.entity.Loan;

public interface LoanScheduleService {

    void generateSchedule(Loan loan);
}
