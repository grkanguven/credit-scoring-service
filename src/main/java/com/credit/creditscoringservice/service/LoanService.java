package com.credit.creditscoringservice.service;

import com.credit.creditscoringservice.dto.LoanDTO;

import java.util.List;

public interface LoanService {

    LoanDTO createLoan(LoanDTO loanDTO);

    LoanDTO getLoanById(Long id);

    List<LoanDTO> getAllLoans();

    LoanDTO updateLoan(Long id, LoanDTO loanDTO);

    void deleteLoan(Long id);

    // AI ve kredi kararı hesaplama
    LoanDTO calculateAiDecision(Long loanId);
}
