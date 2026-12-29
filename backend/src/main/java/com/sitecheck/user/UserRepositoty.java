// communicates with the database
package com.sitecheck.user;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {

	Optional<User> findByEmailIgnoreCaseAndDeletedAtIsNull(String email);
    List<User> findByCompanyIdAndDeletedAtIsNull(UUID companyId);
}