package com.bank.bms.kyc.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagedKycResponse {

    private List<KycCaseResponse> cases;
    private int page;
    private int size;
    private long totalElements;
}
