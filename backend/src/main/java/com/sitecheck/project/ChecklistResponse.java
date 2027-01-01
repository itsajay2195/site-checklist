package com.sitecheck.project;

import java.util.List;
import java.util.UUID;
import com.sitecheck.template.Stage;

public record ChecklistResponse(UUID id, Stage stage, String name, Integer floorNumber, boolean enabled,
        List<ProjectItemResponse> items) {

    static ChecklistResponse from(ProjectChecklist c) {
        return new ChecklistResponse(c.getId(), c.getStage(), c.getName(), c.getFloorNumber(), c.isEnabled(),
                c.getItems().stream()
                        .filter(i -> i.getDeletedAt() == null)
                        .map(ProjectItemResponse::from)
                        .toList());
    }
}
