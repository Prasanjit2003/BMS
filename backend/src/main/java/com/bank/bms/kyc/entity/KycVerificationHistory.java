package com.bank.bms.kyc.entity;

import com.bank.bms.kyc.enum_.KycRejectionReason;
import com.bank.bms.kyc.enum_.KycStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "kyc_verification_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class KycVerificationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long kycCaseId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private KycStatus status;

    @Enumerated(EnumType.STRING)
    private KycRejectionReason rejectionReason;

    @Column(nullable = false)
    private String verifiedBy;

    private LocalDateTime verifiedAt;

    @PrePersist
    void onCreate() {
        this.verifiedAt = LocalDateTime.now();
    }
}
