package com.bank.bms.fraud.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud_blacklist",
       indexes = {
           @Index(name = "idx_fraud_blacklist_value", columnList = "blacklist_value")
       })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FraudBlacklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "blacklist_type", nullable = false, length = 30)
    private String blacklistType; // IP / DEVICE / ACCOUNT

    @Column(name = "blacklist_value", nullable = false, unique = true, length = 200)
    private String blacklistValue;

    @Column(name = "reason", nullable = false, length = 500)
    private String reason;

    @Column(name = "active", nullable = false)
    private boolean active;

    @Column(name = "created_by", nullable = false)
    private Long createdBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
