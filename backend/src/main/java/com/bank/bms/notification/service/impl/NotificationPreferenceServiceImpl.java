package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.dto.request.UpdateNotificationPreferenceRequest;
import com.bank.bms.notification.dto.response.NotificationPreferenceResponse;
import com.bank.bms.notification.entity.NotificationPreference;
import com.bank.bms.notification.repository.NotificationPreferenceRepository;
import com.bank.bms.notification.service.NotificationPreferenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationPreferenceServiceImpl implements NotificationPreferenceService {

    private final NotificationPreferenceRepository preferenceRepository;

    @Override
    public NotificationPreferenceResponse updatePreference(UpdateNotificationPreferenceRequest request) {

        NotificationPreference preference = preferenceRepository
                .findByUserIdAndTypeAndChannel(
                        request.getUserId(),
                        request.getType(),
                        request.getChannel()
                )
                .orElse(
                        NotificationPreference.builder()
                                .userId(request.getUserId())
                                .type(request.getType())
                                .channel(request.getChannel())
                                .build()
                );

        preference.setEnabled(request.getEnabled());

        NotificationPreference saved = preferenceRepository.save(preference);

        return NotificationPreferenceResponse.builder()
                .type(saved.getType())
                .channel(saved.getChannel())
                .enabled(saved.isEnabled())
                .build();
    }

    @Override
    public List<NotificationPreferenceResponse> getUserPreferences(Long userId) {

        return preferenceRepository.findByUserId(userId)
                .stream()
                .map(p ->
                        NotificationPreferenceResponse.builder()
                                .type(p.getType())
                                .channel(p.getChannel())
                                .enabled(p.isEnabled())
                                .build()
                )
                .toList();
    }

    @Override
    public boolean isNotificationEnabled(Long userId, String type, String channel) {

        return preferenceRepository
                .findByUserIdAndTypeAndChannel(
                        userId,
                        com.bank.bms.notification.enum_.NotificationType.valueOf(type),
                        com.bank.bms.notification.enum_.NotificationChannel.valueOf(channel)
                )
                .map(NotificationPreference::isEnabled)
                .orElse(true);
    }
}
