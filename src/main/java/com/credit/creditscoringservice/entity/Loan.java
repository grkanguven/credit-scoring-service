package com.credit.creditscoringservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "loans")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    private Double amount;

    private Integer termMonths; // Kredi vadesi

    private Double interestRate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @Column(nullable = false)
    private String tenantId; // Multi-tenancy

    @Column(nullable = true)
    private String aiDecision; // "APPROVED", "REJECTED"

    private Double aiPredictedScore; // AI tahmin skorları

    // ---- Constructors ----
    public Loan() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Loan(Customer customer, Double amount, Integer termMonths, Double interestRate,
                String tenantId, String aiDecision, Double aiPredictedScore) {
        this.customer = customer;
        this.amount = amount;
        this.termMonths = termMonths;
        this.interestRate = interestRate;
        this.tenantId = tenantId;
        this.aiDecision = aiDecision;
        this.aiPredictedScore = aiPredictedScore;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // ---- Getters & Setters ----
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Integer getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(Integer termMonths) {
        this.termMonths = termMonths;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public String getAiDecision() {
        return aiDecision;
    }

    public void setAiDecision(String aiDecision) {
        this.aiDecision = aiDecision;
    }

    public Double getAiPredictedScore() {
        return aiPredictedScore;
    }

    public void setAiPredictedScore(Double aiPredictedScore) {
        this.aiPredictedScore = aiPredictedScore;
    }
}
