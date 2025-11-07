package com.credit.creditscoringservice.mapper;

import com.credit.creditscoringservice.dto.MetricsDTO;
import com.credit.creditscoringservice.entity.Metrics;
import org.springframework.stereotype.Component;

@Component
public class MetricsMapper {

    public MetricsDTO toDTO(Metrics metrics) {
        MetricsDTO dto = new MetricsDTO();
        dto.setId(metrics.getId());
        dto.setTotalLoans(metrics.getTotalLoans());
        dto.setApprovedCount(metrics.getApprovedCount());
        dto.setRejectedCount(metrics.getRejectedCount());
        dto.setTopFactors(metrics.getTopFactors());
        dto.setTenantId(metrics.getTenantId());
        dto.setCreatedAt(metrics.getCreatedAt());
        return dto;
    }

    public Metrics toEntity(MetricsDTO dto) {
        Metrics metrics = new Metrics();
        metrics.setId(dto.getId());
        metrics.setTotalLoans(dto.getTotalLoans());
        metrics.setApprovedCount(dto.getApprovedCount());
        metrics.setRejectedCount(dto.getRejectedCount());
        metrics.setTopFactors(dto.getTopFactors());
        metrics.setTenantId(dto.getTenantId());
        metrics.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : metrics.getCreatedAt());
        return metrics;
    }
}
