package com.bank.bms.loan.service;

import java.math.BigDecimal;

public interface LoanRepaymentService {

    void repay(Long loanId, Long emiScheduleId, BigDecimal amount);
}
