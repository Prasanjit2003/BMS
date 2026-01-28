package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudStatus {

    OPEN("Case created, awaiting review"),
    UNDER_REVIEW("Under investigation by employee"),
    ACTION_TAKEN("Preventive action applied"),
    CLOSED("Case closed"),
    ESCALATED("Escalated to admin or compliance");

    private final String description;

    FraudStatus(String description) {
        this.description = description;
    }
}
