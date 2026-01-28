package com.bank.bms.analytics.service;

import com.bank.bms.analytics.dto.request.ReportExportRequest;

public interface ReportExportService {

    byte[] exportReport(ReportExportRequest request);
}
