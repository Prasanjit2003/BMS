package com.bank.bms.account.entity;

import com.bank.bms.account.enum_.AccountBlockReason;
import com.bank.bms.account.enum_.AccountStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "account_status_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountStatusHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long accountId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus oldStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus newStatus;

    @Enumerated(EnumType.STRING)
    private AccountBlockReason blockReason;

    @Column(nullable = false)
    private String changedBy;

    private LocalDateTime changedAt;

    @PrePersist
    void onCreate() {
        this.changedAt = LocalDateTime.now();
    }
}
