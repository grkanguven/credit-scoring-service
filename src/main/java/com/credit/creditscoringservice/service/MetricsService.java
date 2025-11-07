package com.credit.creditscoringservice.service;

import com.credit.creditscoringservice.dto.MetricsDTO;

import java.util.List;

public interface MetricsService {

    MetricsDTO createMetrics(MetricsDTO metricsDTO);

    MetricsDTO getMetricsById(Long id);

    List<MetricsDTO> getAllMetrics();

    List<MetricsDTO> getMetricsByTenantId(String tenantId);

    MetricsDTO updateMetrics(Long id, MetricsDTO metricsDTO);

    void deleteMetrics(Long id);

    // AI tahmini ve kredi kararlarına göre Metrics güncelleme
    MetricsDTO calculateMetricsForTenant(String tenantId);
}
