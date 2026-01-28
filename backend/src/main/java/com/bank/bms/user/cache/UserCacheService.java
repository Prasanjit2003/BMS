package com.bank.bms.user.cache;

import com.bank.bms.user.dto.response.UserResponse;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UserCacheService {

    @Cacheable(value = "users", key = "#userId")
    public UserResponse cacheUser(Long userId, UserResponse response) {
        return response;
    }
}
