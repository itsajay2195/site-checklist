package com.sitecheck.template;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ChecklistTemplateRepository extends JpaRepository<ChecklistTemplate, UUID> {

    @Query("""
            SELECT t FROM ChecklistTemplate t
            WHERE t.deletedAt IS NULL
              AND (t.companyId IS NULL OR t.companyId = :companyId)
            ORDER BY t.stage DESC, t.position
            """)
    List<ChecklistTemplate> findVisibleTo(@Param("companyId") UUID companyId);
}