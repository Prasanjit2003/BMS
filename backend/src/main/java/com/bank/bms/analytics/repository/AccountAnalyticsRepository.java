package com.bank.bms.analytics.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.analytics.entity.AnalyticsEntity;
import com.bank.bms.analytics.projection.CountAmountProjection;
import com.bank.bms.analytics.projection.StatusDistributionProjection;

@Repository
public interface AccountAnalyticsRepository extends JpaRepository<AnalyticsEntity, Long>  {

    @Query(
            value = """
                    select count(*) as count, sum(balance) as amount
                    from accounts
                    """,
            nativeQuery = true
    )
    CountAmountProjection totalAccountsAndBalance();

    @Query(
            value = """
                    select status as status, count(*) as count
                    from accounts
                    group by status
                    """,
            nativeQuery = true
    )
    List<StatusDistributionProjection> accountStatusDistribution();
}
