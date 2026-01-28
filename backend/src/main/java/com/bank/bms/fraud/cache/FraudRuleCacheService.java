package com.bank.bms.fraud.cache;

import com.bank.bms.fraud.entity.FraudRule;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FraudRuleCacheService {

    private static final String CACHE_NAME = "fraudRuleCache";

    @Cacheable(value = CACHE_NAME, key = "'ACTIVE_RULES'")
    public List<FraudRule> getActiveRules() {
        return List.of();
    }

    @CacheEvict(value = CACHE_NAME, allEntries = true)
    public void evictAllRules() {
    }
}
