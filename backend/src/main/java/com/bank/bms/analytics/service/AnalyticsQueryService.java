package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.AnalyticsFilterRequest;
import com.bank.bms.analytics.dto.response.PagedAnalyticsResponse;

public interface AnalyticsQueryService<T> {

    PagedAnalyticsResponse<T> query(
            AnalyticsFilterRequest filter,
            int page,
            int size
    );
}
