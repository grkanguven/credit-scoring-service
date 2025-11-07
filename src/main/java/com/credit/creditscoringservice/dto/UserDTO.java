package com.credit.creditscoringservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserDTO {

    private Long id;

    @NotBlank(message = "Username cannot be blank")
    @Size(min = 3, max = 50, message = "Username must be between 3-50 characters")
    private String username;          // entity’de username

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Invalid email format")
    private String email;

    private String role;
    private String tenantId;
    private Double creditScore;       // hesaplanmış skor
    private Double aiPredictedScore;  // AI tahmini skor

    // ---- Constructors ----
    public UserDTO() {}

    public UserDTO(Long id, String username, String email, String role, String tenantId,
                   Double creditScore, Double aiPredictedScore) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.tenantId = tenantId;
        this.creditScore = creditScore;
        this.aiPredictedScore = aiPredictedScore;
    }

    // ---- Getters & Setters ----
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Double getCreditScore() { return creditScore; }
    public void setCreditScore(Double creditScore) { this.creditScore = creditScore; }

    public Double getAiPredictedScore() { return aiPredictedScore; }
    public void setAiPredictedScore(Double aiPredictedScore) { this.aiPredictedScore = aiPredictedScore; }

    @Override
    public String toString() {
        return "UserDTO{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", tenantId='" + tenantId + '\'' +
                ", creditScore=" + creditScore +
                ", aiPredictedScore=" + aiPredictedScore +
                '}';
    }
}
