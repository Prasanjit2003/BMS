package com.bank.bms.notification.cache;

import com.bank.bms.notification.entity.NotificationTemplate;
import com.bank.bms.notification.enum_.NotificationChannel;
import com.bank.bms.notification.enum_.NotificationType;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class NotificationTemplateCacheService {

    private static final String CACHE_NAME = "notificationTemplateCache";

    @Cacheable(
            value = CACHE_NAME,
            key = "#type.name().concat('_').concat(#channel.name())"
    )
    public NotificationTemplate getTemplate(
            NotificationType type,
            NotificationChannel channel
    ) {
        return null;
    }

    @CacheEvict(
            value = CACHE_NAME,
            key = "#type.name().concat('_').concat(#channel.name())"
    )
    public void evictTemplate(
            NotificationType type,
            NotificationChannel channel
    ) {
    }

    @CacheEvict(
            value = CACHE_NAME,
            allEntries = true
    )
    public void evictAllTemplates() {
    }
}
