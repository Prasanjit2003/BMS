package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.PagedAnalyticsResponse;
import com.bank.bms.analytics.service.AnalyticsQueryService;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsQueryServiceImpl<T> implements AnalyticsQueryService<T> {

    @Override
    public PagedAnalyticsResponse<T> query(
            AnalyticsFilterRequest filter,
            int page,
            int size
    ) {
        return PagedAnalyticsResponse.<T>builder()
                .page(page)
                .size(size)
                .totalElements(0)
                .totalPages(0)
                .data(null)
                .build();
    }
}
