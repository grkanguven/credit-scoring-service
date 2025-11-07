package com.credit.creditscoringservice.controller;

import com.credit.creditscoringservice.dto.MetricsDTO;
import com.credit.creditscoringservice.service.MetricsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
public class MetricsController {

    private final MetricsService metricsService;

    @Autowired
    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    
    // CRUD Endpointlerimiz
    // ----------------------

    @PostMapping
    public MetricsDTO createMetrics(@Valid @RequestBody MetricsDTO metricsDTO) {
        return metricsService.createMetrics(metricsDTO);
    }

    @GetMapping("/{id}")
    public MetricsDTO getMetricsById(@PathVariable Long id) {
        return metricsService.getMetricsById(id);
    }

    @GetMapping
    public List<MetricsDTO> getAllMetrics() {
        return metricsService.getAllMetrics();
    }

    @GetMapping("/tenant/{tenantId}")
    public List<MetricsDTO> getMetricsByTenant(@PathVariable String tenantId) {
        return metricsService.getMetricsByTenantId(tenantId);
    }

    @PutMapping("/{id}")
    public MetricsDTO updateMetrics(@PathVariable Long id, @Valid @RequestBody MetricsDTO metricsDTO) {
        return metricsService.updateMetrics(id, metricsDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteMetrics(@PathVariable Long id) {
        metricsService.deleteMetrics(id);
    }

    // ----------------------
    // AI ve Kredi Kararlarına Göre Metrics Hesaplama
    // ----------------------
    @PostMapping("/calculate/{tenantId}")
    public MetricsDTO calculateMetrics(@PathVariable String tenantId) {
        return metricsService.calculateMetricsForTenant(tenantId);
    }
}
