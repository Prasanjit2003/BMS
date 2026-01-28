package com.bank.bms.auth.event;

import java.time.LocalDateTime;

public record AuthEventDTO(
        AuthEventType type,
        Long userId,
        String message,
        LocalDateTime timestamp) {
}
