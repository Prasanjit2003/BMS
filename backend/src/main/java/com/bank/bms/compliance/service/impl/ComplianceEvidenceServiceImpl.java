package com.bank.bms.compliance.service.impl;

import com.bank.bms.compliance.dto.request.ComplianceEvidenceRequest;
import com.bank.bms.compliance.dto.response.ComplianceEvidenceResponse;
import com.bank.bms.compliance.repository.ComplianceEvidenceRepository;
import com.bank.bms.compliance.service.ComplianceEvidenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplianceEvidenceServiceImpl implements ComplianceEvidenceService {

    private final ComplianceEvidenceRepository repository;

    @Override
    public List<ComplianceEvidenceResponse> fetchEvidence(ComplianceEvidenceRequest request) {

        return repository.findAll()
                .stream()
                .map(e -> ComplianceEvidenceResponse.builder()
                        .evidenceType(e.getEvidenceType())
                        .referenceId(e.getReferenceId())
                        .sourceModule(e.getSourceModule())
                        .capturedAt(e.getCapturedAt())
                        .build()
                )
                .toList();
    }
}
