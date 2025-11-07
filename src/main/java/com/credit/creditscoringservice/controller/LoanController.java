package com.credit.creditscoringservice.controller;

import com.credit.creditscoringservice.dto.LoanDTO;
import com.credit.creditscoringservice.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {

    private final LoanService loanService;

    @Autowired
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // -------------------------------
    // Yeni kredi başvurusu oluştur
    // -------------------------------
    @PostMapping
    public ResponseEntity<LoanDTO> createLoan(
            @RequestHeader("X-Tenant-ID") String tenantId,
            @Valid @RequestBody LoanDTO loanDTO) {

        System.out.println("Received Tenant ID: " + tenantId);

        // DTO içine backend tarafında set edebilirsin
        loanDTO.setTenantId(tenantId);

        LoanDTO createdLoan = loanService.createLoan(loanDTO);
        return ResponseEntity.ok(createdLoan);
    }


    // -------------------------------
    // Tüm kredileri listele
    // -------------------------------
    @GetMapping
    public ResponseEntity<List<LoanDTO>> getAllLoans() {
        List<LoanDTO> loans = loanService.getAllLoans();
        return ResponseEntity.ok(loans);
    }

    // -------------------------------
    // Belirli krediyi getir
    // -------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<LoanDTO> getLoanById(@PathVariable Long id) {
        LoanDTO loan = loanService.getLoanById(id);
        return ResponseEntity.ok(loan);
    }

    // -------------------------------
    // AI destekli kredi kararını hesapla
    // -------------------------------
    @PostMapping("/{id}/ai-decision")
    public ResponseEntity<LoanDTO> calculateAiDecision(@PathVariable Long id) {
        LoanDTO updatedLoan = loanService.calculateAiDecision(id);
        return ResponseEntity.ok(updatedLoan);
    }

    // -------------------------------
    // Kredi güncelle
    // -------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<LoanDTO> updateLoan(@PathVariable Long id,
                                              @Valid @RequestBody LoanDTO loanDTO) {
        LoanDTO updatedLoan = loanService.updateLoan(id, loanDTO);
        return ResponseEntity.ok(updatedLoan);
    }

    // -------------------------------
    // Kredi sil
    // -------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLoan(@PathVariable Long id) {
        loanService.deleteLoan(id);
        return ResponseEntity.noContent().build();
    }
}
