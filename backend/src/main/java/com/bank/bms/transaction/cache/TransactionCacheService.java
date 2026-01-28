package com.bank.bms.transaction.cache;

import com.bank.bms.transaction.dto.response.TransactionStatusResponse;
import com.bank.bms.transaction.enum_.TransactionStatus;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class TransactionCacheService {

    private static final String CACHE_NAME = "transaction-status-cache";

    @Cacheable(value = CACHE_NAME, key = "#referenceNumber")
    public TransactionStatusResponse getStatus(String referenceNumber) {
        return null;
    }

    @CachePut(value = CACHE_NAME, key = "#referenceNumber")
    public TransactionStatusResponse updateStatus(
            String referenceNumber,
            TransactionStatus status
    ) {
        return TransactionStatusResponse.builder()
                .referenceNumber(referenceNumber)
                .status(status)
                .build();
    }

    @CacheEvict(value = CACHE_NAME, key = "#referenceNumber")
    public void evict(String referenceNumber) {
    }
}
