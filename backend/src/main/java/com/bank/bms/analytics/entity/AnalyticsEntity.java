package com.bank.bms.analytics.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // any existing table
public class AnalyticsEntity {

    @Id
    @Column(name = "id")
    private Long id;
}
