package com.bank.bms.loan.service.impl;

import com.bank.bms.loan.entity.Loan;
import com.bank.bms.loan.entity.LoanEmiSchedule;
import com.bank.bms.loan.enum_.LoanRepaymentStatus;
import com.bank.bms.loan.repository.LoanEmiScheduleRepository;
import com.bank.bms.loan.service.LoanScheduleService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class LoanScheduleServiceImpl implements LoanScheduleService {

    private final LoanEmiScheduleRepository scheduleRepository;

    public LoanScheduleServiceImpl(LoanEmiScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void generateSchedule(Loan loan) {

        BigDecimal emi = loan.getPrincipalAmount()
                .divide(BigDecimal.valueOf(loan.getTenure()), BigDecimal.ROUND_HALF_UP);

        for (int i = 1; i <= loan.getTenure(); i++) {
            scheduleRepository.save(
                    LoanEmiSchedule.builder()
                            .loanId(loan.getId())
                            .emiNumber(i)
                            .dueDate(LocalDate.now().plusMonths(i))
                            .emiAmount(emi)
                            .status(LoanRepaymentStatus.PENDING)
                            .build()
            );
        }
    }
}
