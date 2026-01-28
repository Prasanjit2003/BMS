package com.bank.bms.notification.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PagedNotificationResponse {

    private List<NotificationResponse> notifications;

    private int page;

    private int size;

    private long totalElements;

    private int totalPages;
}
