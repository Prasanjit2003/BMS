package com.bank.bms.notification.cache;

import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class NotificationPreferenceCacheService {

    private static final String CACHE_NAME = "notificationPreferenceCache";

    @Cacheable(
            value = CACHE_NAME,
            key = "#userId.toString().concat('_').concat(#type.name()).concat('_').concat(#channel.name())"
    )
    public Boolean isNotificationEnabled(
            Long userId,
            NotificationType type,
            NotificationChannel channel
    ) {
        return true;
    }

    @CacheEvict(
            value = CACHE_NAME,
            key = "#userId.toString().concat('_').concat(#type.name()).concat('_').concat(#channel.name())"
    )
    public void evictPreference(
            Long userId,
            NotificationType type,
            NotificationChannel channel
    ) {
    }

    @CacheEvict(
            value = CACHE_NAME,
            allEntries = true
    )
    public void evictAllPreferences() {
    }
}
