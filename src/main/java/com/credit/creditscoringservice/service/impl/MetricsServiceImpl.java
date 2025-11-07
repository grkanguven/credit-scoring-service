package com.credit.creditscoringservice.service.impl;

import com.credit.creditscoringservice.dto.MetricsDTO;
import com.credit.creditscoringservice.entity.Loan;
import com.credit.creditscoringservice.entity.Metrics;
import com.credit.creditscoringservice.mapper.MetricsMapper;
import com.credit.creditscoringservice.repository.LoanRepository;
import com.credit.creditscoringservice.repository.MetricsRepository;
import com.credit.creditscoringservice.service.MetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MetricsServiceImpl implements MetricsService {

    private final MetricsRepository metricsRepository;
    private final MetricsMapper metricsMapper;
    private final LoanRepository loanRepository;

    @Autowired
    public MetricsServiceImpl(MetricsRepository metricsRepository,
                              MetricsMapper metricsMapper,
                              LoanRepository loanRepository) {
        this.metricsRepository = metricsRepository;
        this.metricsMapper = metricsMapper;
        this.loanRepository = loanRepository;
    }

    @Override
    public MetricsDTO createMetrics(MetricsDTO metricsDTO) {
        Metrics metrics = metricsMapper.toEntity(metricsDTO);
        Metrics saved = metricsRepository.save(metrics);
        return metricsMapper.toDTO(saved);
    }

    @Override
    public MetricsDTO getMetricsById(Long id) {
        Metrics metrics = metricsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Metrics not found with id: " + id));
        return metricsMapper.toDTO(metrics);
    }

    @Override
    public List<MetricsDTO> getAllMetrics() {
        return metricsRepository.findAll().stream()
                .map(metricsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<MetricsDTO> getMetricsByTenantId(String tenantId) {
        return metricsRepository.findByTenantId(tenantId).stream()
                .map(metricsMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MetricsDTO updateMetrics(Long id, MetricsDTO metricsDTO) {
        Metrics metrics = metricsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Metrics not found with id: " + id));

        metrics.setTotalLoans(metricsDTO.getTotalLoans());
        metrics.setApprovedCount(metricsDTO.getApprovedCount());
        metrics.setRejectedCount(metricsDTO.getRejectedCount());
        metrics.setTopFactors(metricsDTO.getTopFactors());
        metrics.setTenantId(metricsDTO.getTenantId());

        Metrics updated = metricsRepository.save(metrics);
        return metricsMapper.toDTO(updated);
    }

    @Override
    public void deleteMetrics(Long id) {
        metricsRepository.deleteById(id);
    }

    @Override
    public MetricsDTO calculateMetricsForTenant(String tenantId) {
        // LoanRepository üzerinden tenantId bazlı tüm kredi başvurularını çek
        List<Loan> loans = loanRepository.findByTenantId(tenantId);

        long total = loans.size();
        long approved = loans.stream().filter(l -> "APPROVED".equals(l.getAiDecision())).count();
        long rejected = loans.stream().filter(l -> "REJECTED".equals(l.getAiDecision())).count();

        // Basit topFactors örneği (gerçek AI çıktısı ile değiştirilebilir)
        String topFactors = "income, debt, paymentHistory";

        Metrics metrics = new Metrics();
        metrics.setTenantId(tenantId);
        metrics.setTotalLoans(total);
        metrics.setApprovedCount(approved);
        metrics.setRejectedCount(rejected);
        metrics.setTopFactors(topFactors);

        Metrics saved = metricsRepository.save(metrics);
        return metricsMapper.toDTO(saved);
    }
}
