package com.bank.bms.analytics.repository;

import com.bank.bms.analytics.entity.UserEntity;
import com.bank.bms.analytics.projection.CountAmountProjection;
import com.bank.bms.analytics.projection.TimeSeriesProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CustomerAnalyticsRepository
        extends JpaRepository<UserEntity, Long> {

    @Query(
        value = """
            select count(*) as count, 0 as amount
            from users
            where created_at between :fromDate and :toDate
        """,
        nativeQuery = true
    )
    CountAmountProjection countNewCustomers(
            LocalDate fromDate,
            LocalDate toDate
    );

    @Query(
        value = """
            select date(created_at) as period, count(*) as value
            from users
            where created_at between :fromDate and :toDate
            group by date(created_at)
            order by period
        """,
        nativeQuery = true
    )
    List<TimeSeriesProjection> customerGrowthTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
