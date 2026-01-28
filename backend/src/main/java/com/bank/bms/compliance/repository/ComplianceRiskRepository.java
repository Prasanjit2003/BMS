package com.bank.bms.compliance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.bank.bms.compliance.entity.ComplianceScorecard;
import com.bank.bms.compliance.projection.RiskIndicatorProjection;

@Repository
public interface ComplianceRiskRepository extends JpaRepository<ComplianceScorecard, Long>  {
	
    @Query(
            value = """
                    select risk_level as riskLevel, count(*) as count
                    from compliance_scorecards
                    group by risk_level
                    """,
            nativeQuery = true
    )
    List<RiskIndicatorProjection> riskDistribution();
}
