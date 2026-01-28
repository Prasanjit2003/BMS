package com.bank.bms.auth.audit;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auth_audit_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthAuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String action;

    private String description;

    private String ipAddress;

    private LocalDateTime createdAt;
    
    private String userAgent;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
