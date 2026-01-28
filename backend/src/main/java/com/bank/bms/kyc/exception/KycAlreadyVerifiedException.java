package com.bank.bms.kyc.exception;

public class KycAlreadyVerifiedException extends RuntimeException {

    public KycAlreadyVerifiedException(String message) {
        super(message);
    }
}
