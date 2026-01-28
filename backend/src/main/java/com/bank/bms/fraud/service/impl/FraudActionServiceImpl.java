package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.audit.FraudAuditService;
import com.bank.bms.fraud.dto.request.TakeFraudActionRequest;
import com.bank.bms.fraud.entity.FraudActionHistory;
import com.bank.bms.fraud.event.FraudEventProducer;
import com.bank.bms.fraud.event.FraudEventType;
import com.bank.bms.fraud.repository.FraudActionHistoryRepository;
import com.bank.bms.fraud.service.FraudActionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class FraudActionServiceImpl implements FraudActionService {

    private final FraudActionHistoryRepository actionHistoryRepository;
    private final FraudAuditService fraudAuditService;
    private final FraudEventProducer fraudEventProducer;

    @Override
    public void takeAction(TakeFraudActionRequest request) {

        FraudActionHistory history = FraudActionHistory.builder()
                .fraudCaseId(request.getFraudCaseId())
                .actionType(request.getActionType())
                .performedBy(0L) 
                .remarks(request.getRemarks())
                .performedAt(LocalDateTime.now())
                .build();

        actionHistoryRepository.save(history);

        // 2️⃣ Audit log
        fraudAuditService.logAction(
                request.getFraudCaseId(),
                null,
                "FRAUD_ACTION_EXECUTED_" + request.getActionType().name(),
                0L,
                request.getRemarks()
        );

        fraudEventProducer.publishEvent(
                mapEventType(request.getActionType()),
                null,
                request.getFraudCaseId().toString(),
                Map.of(
                        "actionType", request.getActionType().name(),
                        "remarks", request.getRemarks()
                )
        );
    }

    private FraudEventType mapEventType(Enum<?> actionType) {

        return switch (actionType.name()) {
            case "ACCOUNT_FREEZE" -> FraudEventType.ACCOUNT_BLOCKED;
            case "TRANSACTION_BLOCK" -> FraudEventType.TRANSACTION_BLOCKED;
            case "LOGIN_BLOCK" -> FraudEventType.LOGIN_BLOCKED;
            case "OTP_VERIFICATION" -> FraudEventType.OTP_TRIGGERED;
            default -> FraudEventType.CASE_UPDATED;
        };
    }
}
