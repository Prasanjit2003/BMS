package com.bank.bms.fraud.service;

public interface FraudMonitoringService {

    void monitorHighRiskUsers();

    void monitorRepeatedFailures();
}
