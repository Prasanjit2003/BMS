package com.bank.bms.kyc.cache;

import com.bank.bms.kyc.dto.response.KycStatusResponse;
import com.bank.bms.kyc.enum_.KycStatus;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class KycCacheService {

    private static final String CACHE_NAME = "kyc-status";

    @Cacheable(value = CACHE_NAME, key = "#userId")
    public KycStatusResponse getStatus(Long userId) {
        return null;
    }

    @CachePut(value = CACHE_NAME, key = "#userId")
    public KycStatusResponse updateStatus(Long userId, KycStatus status) {
        return KycStatusResponse.builder()
                .userId(userId)
                .status(status)
                .build();
    }

    @CacheEvict(value = CACHE_NAME, key = "#userId")
    public void evict(Long userId) {
    }
}
