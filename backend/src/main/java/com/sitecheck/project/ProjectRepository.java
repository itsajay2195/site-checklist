package com.sitecheck.project;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, UUID> {

    List<Project> findByCompanyIdAndDeletedAtIsNullOrderByName(UUID companyId);

    Optional<Project> findByIdAndCompanyIdAndDeletedAtIsNull(UUID id, UUID companyId);
}
