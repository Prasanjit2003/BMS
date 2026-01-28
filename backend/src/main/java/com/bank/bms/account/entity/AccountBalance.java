package com.bank.bms.account.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "account_balances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long accountId;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal ledgerBalance;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal availableBalance;

    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        this.ledgerBalance = BigDecimal.ZERO;
        this.availableBalance = BigDecimal.ZERO;
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
