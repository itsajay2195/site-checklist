package com.sitecheck.project;

import java.util.List;

public record ProjectDetailResponse(ProjectResponse project, List<ChecklistResponse> checklists) {
}
