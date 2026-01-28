package com.bank.bms.compliance.cache;

import com.bank.bms.compliance.dto.response.ComplianceScorecardResponse;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplianceScorecardCacheService {

    private static final String CACHE_NAME = "complianceScorecardCache";

    @Cacheable(value = CACHE_NAME, key = "'scorecards'")
    public List<ComplianceScorecardResponse> getScorecards() {
        return null;
    }

    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictScorecards() {
    }
}
