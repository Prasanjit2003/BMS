package com.bank.bms.compliance.cache;

import com.bank.bms.compliance.dto.response.ComplianceDashboardResponse;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class ComplianceDashboardCacheService {

    private static final String CACHE_NAME = "complianceDashboardCache";

    @Cacheable(value = CACHE_NAME, key = "'dashboard'")
    public ComplianceDashboardResponse getDashboard() {
        return null;
    }

    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictDashboard() {
    }
}
