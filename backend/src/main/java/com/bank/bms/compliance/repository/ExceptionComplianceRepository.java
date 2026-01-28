package com.bank.bms.compliance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.compliance.entity.ComplianceExceptionRecord;
import com.bank.bms.compliance.projection.OverrideDistributionProjection;

@Repository
public interface ExceptionComplianceRepository extends JpaRepository<ComplianceExceptionRecord, Long>  {
	
    @Query(
            value = """
                    select action_type as action, count(*) as count
                    from compliance_exceptions
                    group by action_type
                    """,
            nativeQuery = true
    )
    List<OverrideDistributionProjection> overrideDistribution();
}
