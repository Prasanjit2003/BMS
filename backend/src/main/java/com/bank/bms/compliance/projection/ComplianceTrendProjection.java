package com.bank.bms.compliance.projection;

import java.time.LocalDate;

public interface ComplianceTrendProjection {

    LocalDate getPeriod();

    Long getValue();
}
