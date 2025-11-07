package com.credit.creditscoringservice.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class LoanDTO {

    private Long id;

    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    private Double amount;

    @NotNull(message = "Term (months) cannot be null")
    @Min(value = 1, message = "Term must be at least 1 month")
    private Integer termMonths;

    @NotNull(message = "Interest rate cannot be null")
    @DecimalMin(value = "0.0", inclusive = true, message = "Interest rate must be at least 0.0")
    private Double interestRate;

    // --------------------------
    // Tenant bilgisi (opsiyonel request için, backend setliyor)
    // --------------------------
    private String tenantId;

    // AI alanları backend tarafından set edilecek, request’te zorunlu değil
    @Pattern(regexp = "APPROVED|REJECTED", message = "AI Decision must be APPROVED or REJECTED")
    private String aiDecision;

    @DecimalMin(value = "0.0", inclusive = true, message = "AI Predicted Score must be at least 0.0")
    @DecimalMax(value = "100.0", inclusive = true, message = "AI Predicted Score must be at most 100.0")
    private Double aiPredictedScore;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Integer getTermMonths() { return termMonths; }
    public void setTermMonths(Integer termMonths) { this.termMonths = termMonths; }

    public Double getInterestRate() { return interestRate; }
    public void setInterestRate(Double interestRate) { this.interestRate = interestRate; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getAiDecision() { return aiDecision; }
    public void setAiDecision(String aiDecision) { this.aiDecision = aiDecision; }

    public Double getAiPredictedScore() { return aiPredictedScore; }
    public void setAiPredictedScore(Double aiPredictedScore) { this.aiPredictedScore = aiPredictedScore; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
