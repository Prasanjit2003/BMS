package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.request.ComplianceEvidenceRequest;
import com.bank.bms.compliance.dto.response.ComplianceEvidenceResponse;

import java.util.List;

public interface ComplianceEvidenceService {

    List<ComplianceEvidenceResponse> fetchEvidence(
            ComplianceEvidenceRequest request
    );
}
