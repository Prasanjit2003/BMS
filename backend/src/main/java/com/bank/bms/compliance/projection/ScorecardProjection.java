package com.bank.bms.compliance.projection;

public interface ScorecardProjection {

    String getEntityType();

    Long getEntityId();

    Double getScore();
}
