package com.bank.bms.kyc.repository;

import com.bank.bms.kyc.entity.KycDocument;
import com.bank.bms.kyc.enum_.KycDocumentType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KycDocumentRepository extends JpaRepository<KycDocument, Long> {

    List<KycDocument> findByKycCaseId(Long kycCaseId);

    List<KycDocument> findByKycCaseIdAndActiveTrue(Long kycCaseId);

    List<KycDocument> findByKycCaseIdAndDocumentType(Long kycCaseId, KycDocumentType documentType);
}
