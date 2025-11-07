package com.credit.creditscoringservice.repository;

import com.credit.creditscoringservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // username veya email ile kullanıcı bulmak
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    // Tenant bazlı kullanıcı listeleme
    List<User> findByTenantId(String tenantId);
}
