package com.bank.bms.fraud.cache;

import com.bank.bms.fraud.dto.response.FraudRiskScoreResponse;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class FraudRiskCacheService {

    private static final String CACHE_NAME = "fraudRiskCache";

    @Cacheable(value = CACHE_NAME, key = "#userId")
    public FraudRiskScoreResponse getRiskScore(Long userId) {
        return null;
    }

    @CachePut(value = CACHE_NAME, key = "#response.userId")
    public FraudRiskScoreResponse putRiskScore(FraudRiskScoreResponse response) {
        return response;
    }

    @CacheEvict(value = CACHE_NAME, key = "#userId")
    public void evictRiskScore(Long userId) {
    }
}
