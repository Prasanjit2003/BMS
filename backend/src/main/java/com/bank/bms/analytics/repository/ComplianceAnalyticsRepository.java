package com.bank.bms.analytics.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.analytics.entity.AnalyticsEntity;
import com.bank.bms.analytics.projection.CountAmountProjection;
import com.bank.bms.analytics.projection.TimeSeriesProjection;

@Repository
public interface ComplianceAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long>  {
    @Query(
            value = """
                    select count(*) as count, 0 as amount
                    from audit_logs
                    where action like '%OVERRIDE%'
                    """,
            nativeQuery = true
    )
    CountAmountProjection overrideCount();

    @Query(
            value = """
                    select date(created_at) as period, count(*) as value
                    from audit_logs
                    where created_at between :fromDate and :toDate
                    group by date(created_at)
                    order by period
                    """,
            nativeQuery = true
    )
    List<TimeSeriesProjection> auditActivityTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
