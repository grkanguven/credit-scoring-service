package com.credit.creditscoringservice.mapper;

import com.credit.creditscoringservice.dto.LoanDTO;
import com.credit.creditscoringservice.entity.Customer;
import com.credit.creditscoringservice.entity.Loan;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    // Entity --DTO dönüşümü
    public LoanDTO toDTO(Loan loan) {
        LoanDTO dto = new LoanDTO();
        dto.setId(loan.getId());
        dto.setCustomerId(loan.getCustomer() != null ? loan.getCustomer().getId() : null);
        dto.setAmount(loan.getAmount());
        dto.setTermMonths(loan.getTermMonths());
        dto.setInterestRate(loan.getInterestRate());
        dto.setTenantId(loan.getTenantId()); // DTO’ya tenantId’yi entity’den set ediyoruz
        dto.setAiDecision(loan.getAiDecision());
        dto.setAiPredictedScore(loan.getAiPredictedScore());
        dto.setCreatedAt(loan.getCreatedAt());
        dto.setUpdatedAt(loan.getUpdatedAt());
        return dto;
    }

    // DTO → Entity dönüşümü
    public Loan toEntity(LoanDTO dto, Customer customer) {
        Loan loan = new Loan();
        loan.setCustomer(customer);
        loan.setAmount(dto.getAmount());
        loan.setTermMonths(dto.getTermMonths());
        loan.setInterestRate(dto.getInterestRate());

        // tenantId DTO’dan gelmeyecek, service içinde setlenecek
        // loan.setTenantId(dto.getTenantId());

        loan.setAiDecision(dto.getAiDecision());
        loan.setAiPredictedScore(dto.getAiPredictedScore());
        loan.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : java.time.LocalDateTime.now());
        loan.setUpdatedAt(dto.getUpdatedAt() != null ? dto.getUpdatedAt() : java.time.LocalDateTime.now());
        return loan;
    }
}
