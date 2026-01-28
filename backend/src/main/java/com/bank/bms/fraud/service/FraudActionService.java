package com.bank.bms.fraud.service;

import com.bank.bms.fraud.dto.request.TakeFraudActionRequest;

public interface FraudActionService {

    void takeAction(TakeFraudActionRequest request);
}
