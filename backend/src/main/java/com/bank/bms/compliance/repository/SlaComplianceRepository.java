package com.bank.bms.compliance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.compliance.entity.ComplianceSlaRecord;
import com.bank.bms.compliance.projection.SlaBreachProjection;

@Repository
public interface SlaComplianceRepository extends JpaRepository<ComplianceSlaRecord, Long>  {
	
    @Query(
            value = """
                    select process_name as process, count(*) as breachedCount
                    from compliance_sla_records
                    where breached = true
                    group by process_name
                    """,
            nativeQuery = true
    )
    List<SlaBreachProjection> breachedSlas();
}
