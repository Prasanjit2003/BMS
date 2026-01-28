package com.bank.bms.notification.service.impl;

import com.bank.bms.notification.service.EmailNotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class EmailNotificationServiceImpl implements EmailNotificationService {

    @Override
    public void sendEmail(String to, String subject, String body) {
        log.info("EMAIL sent to={} subject={}", to, subject);
    }
}
