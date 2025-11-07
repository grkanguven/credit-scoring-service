package com.credit.creditscoringservice.dto;

import jakarta.validation.constraints.*;

public class CustomerDTO {

    private Long id;

    @NotBlank(message = "Customer name cannot be blank")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone cannot be blank")
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number is invalid")
    private String phone;

    @PositiveOrZero(message = "Credit score must be zero or positive")
    private Double creditScore;

    @PositiveOrZero(message = "AI predicted score must be zero or positive")
    private Double aiPredictedScore;

    @NotBlank(message = "Tenant ID cannot be blank")
    private String tenantId;

    // ---- Constructors ----
    public CustomerDTO() {}

    public CustomerDTO(Long id, String name, String email, String phone,
                       Double creditScore, Double aiPredictedScore, String tenantId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.creditScore = creditScore;
        this.aiPredictedScore = aiPredictedScore;
        this.tenantId = tenantId;
    }

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Double getCreditScore() { return creditScore; }
    public void setCreditScore(Double creditScore) { this.creditScore = creditScore; }

    public Double getAiPredictedScore() { return aiPredictedScore; }
    public void setAiPredictedScore(Double aiPredictedScore) { this.aiPredictedScore = aiPredictedScore; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    // ---- toString ----
    @Override
    public String toString() {
        return "CustomerDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", creditScore=" + creditScore +
                ", aiPredictedScore=" + aiPredictedScore +
                ", tenantId='" + tenantId + '\'' +
                '}';
    }
}
