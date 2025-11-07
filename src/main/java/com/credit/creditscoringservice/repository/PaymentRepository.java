package com.credit.creditscoringservice.repository;

import com.credit.creditscoringservice.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByTenantId(String tenantId);

    List<Payment> findByLoanIdAndTenantId(Long loanId, String tenantId);
}
