package com.bank.bms.analytics.cache;

import com.bank.bms.analytics.dto.response.DashboardMetricResponse;
import com.bank.bms.analytics.enum_.DashboardType;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsDashboardCacheService {

    private static final String CACHE_NAME = "analyticsDashboardCache";

    @Cacheable(
            value = CACHE_NAME,
            key = "#dashboardType.name()"
    )
    public List<DashboardMetricResponse> getDashboardMetrics(
            DashboardType dashboardType
    ) {
        return null;
    }

    @CacheEvict(
            value = CACHE_NAME,
            key = "#dashboardType.name()"
    )
    public void evictDashboard(
            DashboardType dashboardType
    ) {
    }

    @CacheEvict(
            value = CACHE_NAME,
            allEntries = true
    )
    public void evictAllDashboards() {
    }
}
