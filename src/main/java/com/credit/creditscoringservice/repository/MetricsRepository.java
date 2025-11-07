package com.credit.creditscoringservice.repository;

import com.credit.creditscoringservice.entity.Metrics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MetricsRepository extends JpaRepository<Metrics, Long> {
    // Tenant bazlı istatistik çekmek için
    List<Metrics> findByTenantId(String tenantId);
}
