package com.bank.bms.fraud.enum_;

import lombok.Getter;

@Getter
public enum FraudRuleType {

    THRESHOLD("Amount or count threshold based"),
    VELOCITY("Frequency based rule"),
    GEO_LOCATION("Location mismatch"),
    DEVICE_FINGERPRINT("Device behavior mismatch"),
    TIME_BASED("Unusual time activity"),
    PATTERN_BASED("Suspicious usage pattern");

    private final String description;

    FraudRuleType(String description) {
        this.description = description;
    }
}
