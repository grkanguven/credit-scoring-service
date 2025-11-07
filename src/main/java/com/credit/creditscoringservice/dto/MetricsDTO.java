package com.credit.creditscoringservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class MetricsDTO {

    private Long id;

    private Long totalLoans;

    private Long approvedCount;

    private Long rejectedCount;

    @NotBlank(message = "Top factors cannot be blank")
    @Size(max = 500, message = "Top factors must be at most 500 characters")
    private String topFactors;

    @NotBlank(message = "Tenant ID is required")
    @Size(max = 100, message = "Tenant ID must be at most 100 characters")
    private String tenantId;

    private LocalDateTime createdAt;

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getTotalLoans() { return totalLoans; }
    public void setTotalLoans(Long totalLoans) { this.totalLoans = totalLoans; }

    public Long getApprovedCount() { return approvedCount; }
    public void setApprovedCount(Long approvedCount) { this.approvedCount = approvedCount; }

    public Long getRejectedCount() { return rejectedCount; }
    public void setRejectedCount(Long rejectedCount) { this.rejectedCount = rejectedCount; }

    public String getTopFactors() { return topFactors; }
    public void setTopFactors(String topFactors) { this.topFactors = topFactors; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
