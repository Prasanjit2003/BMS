package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudDecision {

    ALLOW("Allow activity"),
    BLOCK("Block activity"),
    STEP_UP_AUTH("Require additional authentication"),
    REVIEW("Manual review required");

    private final String description;

    FraudDecision(String description) {
        this.description = description;
    }
}
