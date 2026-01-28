package com.bank.bms.analytics.projection;

public interface GrowthRateProjection {

    Double getCurrentValue();

    Double getPreviousValue();

    Double getGrowthRate();
}
