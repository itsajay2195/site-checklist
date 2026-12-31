// communicates with the database
package com.sitecheck.user;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, UUID> {

	Optional<User> findByEmailIgnoreCaseAndDeletedAtIsNull(String email);
    List<User> findByCompany_IdAndDeletedAtIsNull(UUID companyId);
    boolean existsByEmailIgnoreCase(String email);
}