package com.bank.bms.compliance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.compliance.entity.CompliancePolicy;
import com.bank.bms.compliance.projection.ComplianceCountProjection;

@Repository
public interface PolicyComplianceRepository extends JpaRepository<CompliancePolicy, Long>  { 
	
    @Query(
            value = """
                    select count(*) as count
                    from compliance_records
                    where status = 'NON_COMPLIANT'
                    """,
            nativeQuery = true
    )
    ComplianceCountProjection nonCompliantCount();
}
