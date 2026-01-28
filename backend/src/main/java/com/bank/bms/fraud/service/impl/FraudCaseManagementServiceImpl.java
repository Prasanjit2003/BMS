package com.bank.bms.fraud.service.impl;

import com.bank.bms.fraud.dto.request.CreateFraudCaseRequest;
import com.bank.bms.fraud.dto.request.UpdateFraudCaseRequest;
import com.bank.bms.fraud.dto.response.FraudCaseResponse;
import com.bank.bms.fraud.entity.FraudCase;
import com.bank.bms.fraud.enum_.FraudStatus;
import com.bank.bms.fraud.repository.FraudCaseRepository;
import com.bank.bms.fraud.service.FraudCaseManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FraudCaseManagementServiceImpl implements FraudCaseManagementService {

    private final FraudCaseRepository fraudCaseRepository;

    @Override
    public FraudCaseResponse createCase(CreateFraudCaseRequest request) {

        FraudCase fraudCase = FraudCase.builder()
                .caseReference(UUID.randomUUID().toString())
                .userId(request.getUserId())
                .fraudType(request.getFraudType())
                .status(FraudStatus.OPEN)
                .openedAt(LocalDateTime.now())
                .remarks(request.getReason())
                .build();

        FraudCase saved = fraudCaseRepository.save(fraudCase);

        return mapToResponse(saved);
    }

    @Override
    public FraudCaseResponse updateCase(UpdateFraudCaseRequest request) {

        FraudCase fraudCase = fraudCaseRepository.findById(request.getFraudCaseId())
                .orElseThrow(() -> new IllegalArgumentException("Fraud case not found"));

        fraudCase.setStatus(request.getStatus());
        fraudCase.setRemarks(request.getRemarks());

        if (request.getStatus() == FraudStatus.CLOSED) {
            fraudCase.setClosedAt(LocalDateTime.now());
        }

        return mapToResponse(fraudCaseRepository.save(fraudCase));
    }

    @Override
    public FraudCaseResponse getCaseById(Long fraudCaseId) {
        return fraudCaseRepository.findById(fraudCaseId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new IllegalArgumentException("Fraud case not found"));
    }

    private FraudCaseResponse mapToResponse(FraudCase fraudCase) {
        return FraudCaseResponse.builder()
                .fraudCaseId(fraudCase.getId())
                .caseReference(fraudCase.getCaseReference())
                .userId(fraudCase.getUserId())
                .fraudType(fraudCase.getFraudType())
                .status(fraudCase.getStatus())
                .remarks(fraudCase.getRemarks())
                .openedAt(fraudCase.getOpenedAt())
                .closedAt(fraudCase.getClosedAt())
                .build();
    }
}
