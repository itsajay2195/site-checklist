package com.sitecheck.project;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectChecklistRepository extends JpaRepository<ProjectChecklist, UUID> {

    // DESIGN before CONSTRUCTION, then in list order
    List<ProjectChecklist> findByProject_IdAndDeletedAtIsNullOrderByStageDescPositionAsc(UUID projectId);
}
