package com.credit.creditscoringservice.service.impl;

import com.credit.creditscoringservice.dto.LoanDTO;
import com.credit.creditscoringservice.entity.Customer;
import com.credit.creditscoringservice.entity.Loan;
import com.credit.creditscoringservice.mapper.LoanMapper;
import com.credit.creditscoringservice.repository.CustomerRepository;
import com.credit.creditscoringservice.repository.LoanRepository;
import com.credit.creditscoringservice.security.TenantContext;
import com.credit.creditscoringservice.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final CustomerRepository customerRepository;
    private final LoanMapper loanMapper;

    @Autowired
    public LoanServiceImpl(LoanRepository loanRepository,
                           CustomerRepository customerRepository,
                           LoanMapper loanMapper) {
        this.loanRepository = loanRepository;
        this.customerRepository = customerRepository;
        this.loanMapper = loanMapper;
    }

    @Override
    public LoanDTO createLoan(LoanDTO loanDTO) {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        Customer customer = customerRepository.findByIdAndTenantId(loanDTO.getCustomerId(), tenantId)
                .orElseThrow(() -> new RuntimeException("Customer not found or inaccessible"));

        Loan loan = loanMapper.toEntity(loanDTO, customer);
        loan.setTenantId(tenantId);

        Loan saved = loanRepository.save(loan);
        return loanMapper.toDTO(saved);
    }

    @Override
    public LoanDTO getLoanById(Long id) {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        Loan loan = loanRepository.findById(id)
                .filter(l -> tenantId.equals(l.getTenantId()))
                .orElseThrow(() -> new RuntimeException("Loan not found or not accessible"));

        return loanMapper.toDTO(loan);
    }

    @Override
    public List<LoanDTO> getAllLoans() {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        return loanRepository.findByTenantId(tenantId)
                .stream()
                .map(loanMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public LoanDTO updateLoan(Long id, LoanDTO loanDTO) {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        Loan loan = loanRepository.findById(id)
                .filter(l -> tenantId.equals(l.getTenantId()))
                .orElseThrow(() -> new RuntimeException("Loan not found or not accessible"));

        if (loanDTO.getAmount() != null) loan.setAmount(loanDTO.getAmount());
        if (loanDTO.getTermMonths() != null) loan.setTermMonths(loanDTO.getTermMonths());
        if (loanDTO.getInterestRate() != null) loan.setInterestRate(loanDTO.getInterestRate());

        Loan updated = loanRepository.save(loan);
        return loanMapper.toDTO(updated);
    }

    @Override
    public void deleteLoan(Long id) {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        Loan loan = loanRepository.findById(id)
                .filter(l -> tenantId.equals(l.getTenantId()))
                .orElseThrow(() -> new RuntimeException("Loan not found or not accessible"));

        loanRepository.delete(loan);
    }

    @Override
    public LoanDTO calculateAiDecision(Long loanId) {
        String tenantId = TenantContext.getCurrentTenant();
        if (tenantId == null || tenantId.isBlank()) {
            throw new RuntimeException("Tenant is not set");
        }

        Loan loan = loanRepository.findById(loanId)
                .filter(l -> tenantId.equals(l.getTenantId()))
                .orElseThrow(() -> new RuntimeException("Loan not found or not accessible"));

        double amount = loan.getAmount() != null ? loan.getAmount() : 0.0;
        int term = loan.getTermMonths() != null ? loan.getTermMonths() : 0;

        double score = 100 - (amount / 1000) - term;
        String decision = score > 50 ? "APPROVED" : "REJECTED";

        loan.setAiPredictedScore(score);
        loan.setAiDecision(decision);

        Loan updated = loanRepository.save(loan);
        return loanMapper.toDTO(updated);
    }
}
