package com.bank.bms.analytics.service.impl;

import com.bank.bms.analytics.dto.request.ReportExportRequest;
import com.bank.bms.analytics.service.ReportExportService;
import org.springframework.stereotype.Service;

@Service
public class ReportExportServiceImpl implements ReportExportService {

    @Override
    public byte[] exportReport(ReportExportRequest request) {
        return new byte[0];
    }
}
