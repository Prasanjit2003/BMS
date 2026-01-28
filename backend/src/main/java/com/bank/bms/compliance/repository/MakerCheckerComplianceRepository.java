package com.bank.bms.compliance.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.compliance.entity.ComplianceRecord;
import com.bank.bms.compliance.projection.ComplianceCountProjection;
import com.bank.bms.compliance.projection.ComplianceTrendProjection;

@Repository
public interface MakerCheckerComplianceRepository extends JpaRepository<ComplianceRecord, Long>  {
	
    @Query(
            value = """
                    select count(*) as count
                    from compliance_records
                    where module_type = :moduleType
                    """,
            nativeQuery = true
    )
    ComplianceCountProjection countByModule(String moduleType);

    @Query(
            value = """
                    select date(detected_at) as period, count(*) as value
                    from compliance_records
                    where detected_at between :fromDate and :toDate
                    group by date(detected_at)
                    order by period
                    """,
            nativeQuery = true
    )
    List<ComplianceTrendProjection> makerCheckerTrend(
            LocalDate fromDate,
            LocalDate toDate
    );
}
