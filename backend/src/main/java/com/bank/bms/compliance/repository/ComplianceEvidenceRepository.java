package com.bank.bms.compliance.repository;

import com.bank.bms.compliance.entity.ComplianceEvidence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplianceEvidenceRepository extends JpaRepository<ComplianceEvidence, Long> {

    List<ComplianceEvidence> findByComplianceRecordId(Long complianceRecordId);
}
