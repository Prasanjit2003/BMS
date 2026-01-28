package com.bank.bms.analytics.enum_;

import lombok.Getter;

@Getter
public enum TrendType {

    MOM("Month over month"),
    YOY("Year over year");

    private final String description;

    TrendType(String description) {
        this.description = description;
    }
}
