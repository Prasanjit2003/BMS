package com.bank.bms.compliance.service;

import com.bank.bms.compliance.dto.response.ComplianceScorecardResponse;

import java.util.List;

public interface ComplianceScorecardService {

    List<ComplianceScorecardResponse> generateScorecards();
}
