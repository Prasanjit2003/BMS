package com.bank.bms.fraud.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagedFraudCaseResponse {

    private List<FraudCaseResponse> cases;

    private Integer page;

    private Integer size;

    private Long totalElements;

    private Integer totalPages;
}
