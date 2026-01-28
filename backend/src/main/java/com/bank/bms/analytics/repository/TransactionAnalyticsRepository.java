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
public interface TransactionAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long>  {
	
    @Query(
            value = """
                    select count(*) as count, sum(amount) as amount
                    from transactions
                    where created_at between :fromDate and :toDate
                    """,
            nativeQuery = true
    )
    CountAmountProjection transactionVolume(
            LocalDate fromDate,
            LocalDate toDate
    );

    @Query(
            value = """
                    select date(created_at) as period, sum(amount) as value
                    from transactions
                    where created_at between :fromDate and :toDate
                    group by date(created_at)
                    order by period
                    """,
            nativeQuery = true
    )
    List<TimeSeriesProjection> transactionTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
