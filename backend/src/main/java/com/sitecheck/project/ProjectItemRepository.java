package com.sitecheck.project;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectItemRepository extends JpaRepository<ProjectItem, UUID> {

    boolean existsByParentIdAndDeletedAtIsNull(UUID parentId);
}
