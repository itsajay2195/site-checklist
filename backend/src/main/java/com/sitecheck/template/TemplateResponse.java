
package com.sitecheck.template;

import java.util.UUID;
import java.util.List;

public record TemplateResponse(UUID id, Stage stage, String name, boolean defaultEnabled,
        List<ItemResponse> items) {
    static TemplateResponse from(ChecklistTemplate t) {
        return new TemplateResponse(t.getId(), t.getStage(), t.getName(), t.isDefaultEnabled(),
                t.getItems().stream()
                        .filter(i -> i.getDeletedAt() == null)
                        .map(ItemResponse::from)
                        .toList());
    }
}