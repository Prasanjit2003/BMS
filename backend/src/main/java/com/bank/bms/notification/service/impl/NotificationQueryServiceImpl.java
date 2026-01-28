package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.dto.request.NotificationSearchRequest;
import com.bank.bms.notification.dto.response.NotificationResponse;
import com.bank.bms.notification.dto.response.PagedNotificationResponse;
import com.bank.bms.notification.repository.NotificationRepository;
import com.bank.bms.notification.service.NotificationQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationQueryServiceImpl implements NotificationQueryService {

    private final NotificationRepository notificationRepository;

    @Override
    public PagedNotificationResponse searchNotifications(
            NotificationSearchRequest request,
            int page,
            int size
    ) {

        List<NotificationResponse> responses =
                notificationRepository.findAll()
                        .stream()
                        .map(n ->
                                NotificationResponse.builder()
                                        .notificationId(n.getId())
                                        .type(n.getType())
                                        .channel(n.getChannel())
                                        .priority(n.getPriority())
                                        .status(n.getStatus())
                                        .subject(n.getSubject())
                                        .content(n.getContent())
                                        .createdAt(n.getCreatedAt())
                                        .sentAt(n.getSentAt())
                                        .build()
                        )
                        .toList();

        return PagedNotificationResponse.builder()
                .notifications(responses)
                .page(page)
                .size(size)
                .totalElements(responses.size())
                .totalPages(1)
                .build();
    }
}
