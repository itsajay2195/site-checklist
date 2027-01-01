package com.sitecheck.template;
import java.util.UUID;

public record ItemResponse(UUID id, UUID parentId, String title, int position) {
    static ItemResponse from(TemplateItem item) {
        return new ItemResponse(item.getId(), item.getParentId(), item.getTitle(), item.getPosition());
    }
}
