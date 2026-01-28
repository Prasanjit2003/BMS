package com.bank.bms.loan.cache;

import com.bank.bms.loan.dto.response.LoanStatusResponse;
import com.bank.bms.loan.enum_.LoanStatus;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class LoanCacheService {

    private static final String CACHE_NAME = "loan-status-cache";

    @Cacheable(value = CACHE_NAME, key = "#loanNumber")
    public LoanStatusResponse getStatus(String loanNumber) {
        return null;
    }

    @CachePut(value = CACHE_NAME, key = "#loanNumber")
    public LoanStatusResponse updateStatus(String loanNumber, LoanStatus status) {
        return LoanStatusResponse.builder()
                .loanNumber(loanNumber)
                .status(status)
                .build();
    }

    @CacheEvict(value = CACHE_NAME, key = "#loanNumber")
    public void evict(String loanNumber) {
    }
}
