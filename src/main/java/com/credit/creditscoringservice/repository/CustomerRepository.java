package com.credit.creditscoringservice.repository;

import com.credit.creditscoringservice.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // Email + tenant ile arama (login veya unique email kontrolü için)
    Optional<Customer> findByEmailAndTenantId(String email, String tenantId);

    // Id + tenant ile arama (loan oluşturma gibi işlemler için)
    Optional<Customer> findByIdAndTenantId(Long id, String tenantId);

    // İsteğe bağlı: tenantId ile tüm customer’ları listeleme
    List<Customer> findByTenantId(String tenantId);
}
