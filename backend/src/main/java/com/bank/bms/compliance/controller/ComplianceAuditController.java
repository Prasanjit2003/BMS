package com.bank.bms.compliance.controller;

import com.bank.bms.compliance.dto.request.ComplianceEvidenceRequest;
import com.bank.bms.compliance.dto.response.ComplianceEvidenceResponse;
import com.bank.bms.compliance.service.ComplianceEvidenceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance/audit")
@RequiredArgsConstructor
public class ComplianceAuditController {

    private final ComplianceEvidenceService complianceEvidenceService;

    @PostMapping("/evidence")
    public List<ComplianceEvidenceResponse> evidence(
            @RequestBody ComplianceEvidenceRequest request
    ) {
        return complianceEvidenceService.fetchEvidence(request);
    }
}
