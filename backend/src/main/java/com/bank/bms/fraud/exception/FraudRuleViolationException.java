package com.bank.bms.fraud.exception;

public class FraudRuleViolationException extends RuntimeException {

    public FraudRuleViolationException(String message) {
        super(message);
    }
}
