package com.bank.bms.compliance.repository;

import com.bank.bms.compliance.projection.ComplianceTrendProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.time.LocalDate;
import java.util.List;

public interface ComplianceAuditRepository extends Repository<Void, Long> {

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
    List<ComplianceTrendProjection> auditActivityTrend(
        LocalDate fromDate,
        LocalDate toDate
    );
}
