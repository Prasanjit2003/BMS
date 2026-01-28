package com.bank.bms.compliance.cache;

import com.bank.bms.compliance.dto.request.ComplianceExportRequest;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ComplianceReportCacheService {

    private static final String CACHE_NAME = "complianceReportCache";

    @Cacheable(
            value = CACHE_NAME,
            key = "#request.format.name().concat('_').concat(#request.filter.fromDate.toString()).concat('_').concat(#request.filter.toDate.toString())"
    )
    public byte[] getCachedReport(ComplianceExportRequest request) {
        return null;
    }

    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictAllReports() {
    }
}
