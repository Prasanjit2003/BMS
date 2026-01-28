package com.bank.bms.auth.entity;

import com.bank.bms.auth.enum_.AccountLockStatus;
import com.bank.bms.auth.enum_.AuthRole;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auth_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    @Column(nullable = false, unique = true)
    private String email;

    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private AuthRole role;

    private int failedAttempts;

    @Enumerated(EnumType.STRING)
    private AccountLockStatus lockStatus;

    private LocalDateTime lockUntil;

    private String externalUserId;
    private String identityProvider;
}
