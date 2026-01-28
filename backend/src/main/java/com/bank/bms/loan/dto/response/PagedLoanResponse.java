package com.bank.bms.loan.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedLoanResponse {

    private List<LoanResponse> loans;
    private int page;
    private int size;
    private long totalElements;
}
