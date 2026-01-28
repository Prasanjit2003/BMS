package com.bank.bms.auth.entity;

import com.bank.bms.auth.enum_.TokenStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String token;

    private Long userId;

    private LocalDateTime expiry;

    @Enumerated(EnumType.STRING)
    private TokenStatus status;
}
