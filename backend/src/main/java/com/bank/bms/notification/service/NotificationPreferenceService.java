package com.bank.bms.notification.service;

import com.bank.bms.notification.dto.request.UpdateNotificationPreferenceRequest;
import com.bank.bms.notification.dto.response.NotificationPreferenceResponse;

import java.util.List;

public interface NotificationPreferenceService {

    NotificationPreferenceResponse updatePreference(UpdateNotificationPreferenceRequest request);

    List<NotificationPreferenceResponse> getUserPreferences(Long userId);

    boolean isNotificationEnabled(
            Long userId,
            String type,
            String channel
    );
}
