package com.bank.bms.loan.entity;

import com.bank.bms.loan.enum_.LoanStatus;
import com.bank.bms.loan.enum_.LoanTenureUnit;
import com.bank.bms.loan.enum_.LoanType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loans")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String loanNumber;

    @Column(nullable = false)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType loanType;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal principalAmount;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    @Column(nullable = false)
    private int tenure;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanTenureUnit tenureUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal outstandingAmount;

    private LocalDateTime appliedAt;
    private LocalDateTime approvedAt;
    private LocalDateTime disbursedAt;
    private LocalDateTime closedAt;

    @PrePersist
    void onCreate() {
        this.appliedAt = LocalDateTime.now();
        this.status = LoanStatus.APPLIED;
        this.outstandingAmount = this.principalAmount;
    }
}
