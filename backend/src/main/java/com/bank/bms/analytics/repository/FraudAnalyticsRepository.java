package com.bank.bms.analytics.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.analytics.entity.AnalyticsEntity;
import com.bank.bms.analytics.projection.RiskDistributionProjection;
import com.bank.bms.analytics.projection.TimeSeriesProjection;

@Repository
public interface FraudAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long>  {

    @Query(
            value = """
                    select severity as risk, count(*) as count
                    from fraud_alerts
                    group by severity
                    """,
            nativeQuery = true
    )
    List<RiskDistributionProjection> fraudRiskDistribution();

    @Query(
            value = """
                    select date(created_at) as period, count(*) as value
                    from fraud_cases
                    where created_at between :fromDate and :toDate
                    group by date(created_at)
                    order by period
                    """,
            nativeQuery = true
    )
    List<TimeSeriesProjection> fraudTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
