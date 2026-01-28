package com.bank.bms.kyc.service.impl;

import com.bank.bms.kyc.dto.request.UploadKycDocumentRequest;
import com.bank.bms.kyc.dto.response.KycDocumentResponse;
import com.bank.bms.kyc.entity.KycCase;
import com.bank.bms.kyc.entity.KycDocument;
import com.bank.bms.kyc.repository.KycCaseRepository;
import com.bank.bms.kyc.repository.KycDocumentRepository;
import com.bank.bms.kyc.service.KycDocumentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KycDocumentServiceImpl implements KycDocumentService {

    private final KycCaseRepository kycCaseRepository;
    private final KycDocumentRepository kycDocumentRepository;

    public KycDocumentServiceImpl(
            KycCaseRepository kycCaseRepository,
            KycDocumentRepository kycDocumentRepository
    ) {
        this.kycCaseRepository = kycCaseRepository;
        this.kycDocumentRepository = kycDocumentRepository;
    }

    @Override
    public KycDocumentResponse upload(Long userId, UploadKycDocumentRequest request) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId).orElseThrow();

        KycDocument document = kycDocumentRepository.save(
                KycDocument.builder()
                        .kycCaseId(kycCase.getId())
                        .documentType(request.getDocumentType())
                        .documentUrl(request.getDocumentUrl())
                        .active(true)
                        .build()
        );

        return KycDocumentResponse.builder()
                .documentId(document.getId())
                .documentType(document.getDocumentType())
                .documentUrl(document.getDocumentUrl())
                .active(document.isActive())
                .build();
    }

    @Override
    public List<KycDocumentResponse> getActiveDocuments(Long userId) {

        KycCase kycCase = kycCaseRepository.findByUserId(userId).orElseThrow();

        return kycDocumentRepository.findByKycCaseIdAndActiveTrue(kycCase.getId())
                .stream()
                .map(doc -> KycDocumentResponse.builder()
                        .documentId(doc.getId())
                        .documentType(doc.getDocumentType())
                        .documentUrl(doc.getDocumentUrl())
                        .active(doc.isActive())
                        .build())
                .toList();
    }
}
