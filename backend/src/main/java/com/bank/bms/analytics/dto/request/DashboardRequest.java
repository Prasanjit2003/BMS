package com.bank.bms.analytics.dto.request;

import com.bank.bms.analytics.enum_.DashboardType;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardRequest {

    private DashboardType dashboardType;
}
