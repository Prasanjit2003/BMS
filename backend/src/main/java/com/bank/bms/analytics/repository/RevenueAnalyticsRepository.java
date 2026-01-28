package com.bank.bms.analytics.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.analytics.entity.AnalyticsEntity;
import com.bank.bms.analytics.projection.RevenueSplitProjection;
import com.bank.bms.analytics.projection.TimeSeriesProjection;

@Repository
public interface RevenueAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long>  {
	
    @Query(
            value = """
                    select source as source, sum(amount) as amount
                    from revenue_ledger
                    group by source
                    """,
            nativeQuery = true
    )
    List<RevenueSplitProjection> revenueSplit();

    @Query(
            value = """
                    select date(created_at) as period, sum(amount) as value
                    from revenue_ledger
                    where created_at between :fromDate and :toDate
                    group by date(created_at)
                    order by period
                    """,
            nativeQuery = true
    )
    List<TimeSeriesProjection> revenueTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
