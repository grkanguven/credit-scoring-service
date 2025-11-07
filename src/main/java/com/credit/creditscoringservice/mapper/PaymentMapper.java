package com.credit.creditscoringservice.mapper;

import com.credit.creditscoringservice.dto.PaymentDTO;
import com.credit.creditscoringservice.entity.Loan;
import com.credit.creditscoringservice.entity.Payment;
import com.credit.creditscoringservice.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    private final LoanRepository loanRepository;

    @Autowired
    public PaymentMapper(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    public PaymentDTO toDTO(Payment payment) {
        if (payment == null) return null;
        PaymentDTO dto = new PaymentDTO();
        dto.setId(payment.getId());
        dto.setLoanId(payment.getLoan().getId());
        dto.setAmount(payment.getAmount());
        dto.setPaymentDate(payment.getPaymentDate());
        dto.setStatus(payment.getStatus());
        dto.setTenantId(payment.getTenantId());
        return dto;
    }

    public Payment toEntity(PaymentDTO dto) {
        if (dto == null) return null;
        Payment payment = new Payment();
        Loan loan = loanRepository.findById(dto.getLoanId())
                .orElseThrow(() -> new RuntimeException("Loan not found with id: " + dto.getLoanId()));
        payment.setLoan(loan);
        payment.setAmount(dto.getAmount());
        payment.setPaymentDate(dto.getPaymentDate() != null ? dto.getPaymentDate() : java.time.LocalDateTime.now());
        payment.setStatus(dto.getStatus() != null ? dto.getStatus() : "PENDING");
        payment.setTenantId(dto.getTenantId() != null ? dto.getTenantId() : "default");
        return payment;
    }
}
