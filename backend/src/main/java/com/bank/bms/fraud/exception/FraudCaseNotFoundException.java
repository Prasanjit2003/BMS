package com.bank.bms.fraud.exception;

public class FraudCaseNotFoundException extends RuntimeException {

    public FraudCaseNotFoundException(Long caseId) {
        super("Fraud case not found with id: " + caseId);
    }

    public FraudCaseNotFoundException(String reference) {
        super("Fraud case not found with reference: " + reference);
    }
}
