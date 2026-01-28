package com.bank.bms.analytics.cache;

import com.bank.bms.analytics.dto.request.ReportExportRequest;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class AnalyticsReportCacheService {

    private static final String CACHE_NAME = "analyticsReportCache";

    @Cacheable(
            value = CACHE_NAME,
            key = "#request.format.name().concat('_').concat(#request.filters.fromDate.toString()).concat('_').concat(#request.filters.toDate.toString())"
    )
    public byte[] getCachedReport(
            ReportExportRequest request
    ) {
        return null;
    }

    @CacheEvict(
            value = CACHE_NAME,
            allEntries = true
    )
    public void evictAllReports() {
    }
}
