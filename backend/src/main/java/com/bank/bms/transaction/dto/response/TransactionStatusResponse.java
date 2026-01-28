package com.bank.bms.transaction.dto.response;

import com.bank.bms.transaction.enum_.TransactionStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionStatusResponse {

    private String referenceNumber;
    private TransactionStatus status;
}
