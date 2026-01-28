package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.entity.FraudRiskProfile;
import com.bank.bms.fraud.enum_.FraudSeverity;
import com.bank.bms.fraud.event.FraudEventProducer;
import com.bank.bms.fraud.event.FraudEventType;
import com.bank.bms.fraud.repository.FraudAlertRepository;
import com.bank.bms.fraud.repository.FraudRiskProfileRepository;
import com.bank.bms.fraud.service.FraudMonitoringService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FraudMonitoringServiceImpl implements FraudMonitoringService {

    private static final int HIGH_RISK_THRESHOLD = 80;

    private final FraudRiskProfileRepository riskProfileRepository;
    private final FraudAlertRepository fraudAlertRepository;
    private final FraudEventProducer fraudEventProducer;

    @Override
    public void monitorHighRiskUsers() {

        List<FraudRiskProfile> highRiskUsers =
                riskProfileRepository.findAll()
                        .stream()
                        .filter(profile -> profile.getRiskScore() >= HIGH_RISK_THRESHOLD)
                        .toList();

        for (FraudRiskProfile profile : highRiskUsers) {

            fraudEventProducer.publishEvent(
                    FraudEventType.CASE_ESCALATED,
                    profile.getUserId(),
                    profile.getUserId().toString(),
                    Map.of(
                            "riskScore", profile.getRiskScore(),
                            "riskLevel", profile.getRiskLevel()
                    )
            );
        }
    }

    @Override
    public void monitorRepeatedFailures() {

        fraudAlertRepository.findBySeverity(FraudSeverity.CRITICAL)
                .forEach(alert -> fraudEventProducer.publishEvent(
                        FraudEventType.ALERT_RAISED,
                        alert.getUserId(),
                        alert.getReferenceId(),
                        Map.of(
                                "severity", alert.getSeverity().name(),
                                "fraudType", alert.getFraudType().name()
                        )
                ));
    }
}
