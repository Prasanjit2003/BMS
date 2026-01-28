package com.bank.bms.compliance.event;

import lombok.Getter;

@Getter
public enum ComplianceEventType {

    OVERRIDE_DONE("Override action completed"),
    POLICY_VIOLATION("Policy violation detected"),
    SLA_BREACH("SLA breach detected"),
    MAKER_CHECKER_BYPASS("Maker checker bypassed");

    private final String description;

    ComplianceEventType(String description) {
        this.description = description;
    }
}
