package com.bank.bms.loan.dto.response;

import com.bank.bms.loan.enum_.LoanRepaymentStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class EmiScheduleResponse {

    private int emiNumber;
    private LocalDate dueDate;
    private BigDecimal emiAmount;
    private LoanRepaymentStatus status;
}
