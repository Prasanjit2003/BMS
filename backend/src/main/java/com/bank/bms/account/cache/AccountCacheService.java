package com.bank.bms.account.cache;

import com.bank.bms.account.dto.response.AccountResponse;
import com.bank.bms.account.enum_.AccountStatus;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class AccountCacheService {

    private static final String CACHE_NAME = "account-cache";

    @Cacheable(value = CACHE_NAME, key = "#accountId")
    public AccountResponse get(Long accountId) {
        return null;
    }

    @CachePut(value = CACHE_NAME, key = "#accountId")
    public AccountResponse update(
            Long accountId,
            AccountStatus status,
            boolean debitBlocked,
            boolean creditBlocked
    ) {
        return AccountResponse.builder()
                .accountId(accountId)
                .status(status)
                .debitBlocked(debitBlocked)
                .creditBlocked(creditBlocked)
                .build();
    }

    @CacheEvict(value = CACHE_NAME, key = "#accountId")
    public void evict(Long accountId) {
    }
}
