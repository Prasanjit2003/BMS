package com.bank.bms.loan.entity;

import com.bank.bms.loan.enum_.LoanRepaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_repayments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanRepayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long loanId;

    @Column(nullable = false)
    private Long emiScheduleId;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal amountPaid;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanRepaymentStatus status;

    private LocalDateTime paidAt;

    @PrePersist
    void onCreate() {
        this.paidAt = LocalDateTime.now();
    }
}
