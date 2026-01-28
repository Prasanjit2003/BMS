package com.bank.bms.fraud.exception;

public class FraudActionNotAllowedException extends RuntimeException {

    public FraudActionNotAllowedException(String action) {
        super("Fraud action not allowed: " + action);
    }
}
