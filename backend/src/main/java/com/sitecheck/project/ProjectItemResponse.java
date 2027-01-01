package com.sitecheck.project;

import java.time.Instant;
import java.util.UUID;

public record ProjectItemResponse(UUID id, UUID parentId, String title, int position, ItemStatus status,
        String remarks, UUID updatedBy, Instant updatedAt) {

    static ProjectItemResponse from(ProjectItem i) {
        return new ProjectItemResponse(i.getId(), i.getParentId(), i.getTitle(), i.getPosition(), i.getStatus(),
                i.getRemarks(), i.getUpdatedBy(), i.getUpdatedAt());
    }
}
