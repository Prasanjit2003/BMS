package com.bank.bms.analytics.projection;

import java.time.LocalDate;

public interface TimeSeriesProjection {

    LocalDate getPeriod();

    Number getValue();
}
