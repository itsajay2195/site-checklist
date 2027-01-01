package com.sitecheck.project;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import com.sitecheck.template.ChecklistTemplate;
import com.sitecheck.template.TemplateItem;
import com.sitecheck.template.TemplateService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProjectService {

    private final ProjectRepository projects;
    private final ProjectChecklistRepository checklists;
    private final ProjectItemRepository items;
    private final ItemStatusHistoryRepository history;
    private final TemplateService templateService;

    public ProjectService(ProjectRepository projects, ProjectChecklistRepository checklists,
            ProjectItemRepository items, ItemStatusHistoryRepository history, TemplateService templateService) {
        this.projects = projects;
        this.checklists = checklists;
        this.items = items;
        this.history = history;
        this.templateService = templateService;
    }

    // One transaction: we get the project with all its checklists, or nothing
    @Transactional
    public ProjectResponse create(UUID companyId, CreateProjectRequest request) {
        Project project = projects.save(new Project(companyId, request.name().trim(), request.address(),
                request.latitude(), request.longitude(), request.floorCount()));
        for (ChecklistTemplate template : templateService.visibleTo(companyId)) {
            copy(template, project);
        }
        return ProjectResponse.from(project);
    }

    private void copy(ChecklistTemplate template, Project project) {
        ProjectChecklist checklist = checklists.save(new ProjectChecklist(project, template.getId(),
                template.getStage(), template.getName(), template.getPosition(), template.isDefaultEnabled()));

        List<TemplateItem> originals = template.getItems().stream()
                .filter(i -> i.getDeletedAt() == null)
                .toList();

        // First copy every item, remembering which copy came from which original
        Map<UUID, ProjectItem> copies = new HashMap<>();
        for (TemplateItem original : originals) {
            copies.put(original.getId(),
                    items.save(new ProjectItem(checklist, original.getTitle(), original.getPosition())));
        }
        // Then point each sub-item at the copy of its parent, not at the template's item
        for (TemplateItem original : originals) {
            ProjectItem parent = copies.get(original.getParentId());
            if (parent != null) {
                copies.get(original.getId()).setParentId(parent.getId());
            }
        }
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> list(UUID companyId) {
        return projects.findByCompanyIdAndDeletedAtIsNullOrderByName(companyId).stream()
                .map(ProjectResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectDetailResponse get(UUID companyId, UUID projectId) {
        Project project = find(companyId, projectId);
        List<ChecklistResponse> lists = checklists
                .findByProject_IdAndDeletedAtIsNullOrderByStageDescPositionAsc(project.getId()).stream()
                .map(ChecklistResponse::from)
                .toList();
        return new ProjectDetailResponse(ProjectResponse.from(project), lists);
    }

    @Transactional
    public ChecklistResponse updateChecklist(UUID companyId, UUID projectId, UUID checklistId, boolean enabled) {
        Project project = find(companyId, projectId);
        ProjectChecklist checklist = checklists.findById(checklistId)
                .filter(c -> c.getProject().getId().equals(project.getId()))
                .orElseThrow(() -> notFound("Checklist not found"));
        checklist.setEnabled(enabled);
        return ChecklistResponse.from(checklist);
    }

    @Transactional
    public ProjectItemResponse updateItem(UUID companyId, UUID userId, UUID projectId, UUID itemId,
            UpdateItemRequest request) {
        Project project = find(companyId, projectId);
        ProjectItem item = items.findById(itemId)
                .filter(i -> i.getDeletedAt() == null)
                .filter(i -> i.getChecklist().getProject().getId().equals(project.getId()))
                .orElseThrow(() -> notFound("Item not found"));

        if (items.existsByParentIdAndDeletedAtIsNull(item.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Update the sub-items instead");
        }
        String remarks = request.remarks() == null || request.remarks().isBlank() ? null : request.remarks().trim();
        boolean needsRemarks = request.status() == ItemStatus.FAIL || request.status() == ItemStatus.NOT_APPLICABLE;
        if (needsRemarks && remarks == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Remarks are required for this status");
        }

        item.changeStatus(request.status(), remarks, userId);
        history.save(new ItemStatusHistory(item));
        return ProjectItemResponse.from(item);
    }

    // Looking up by id AND company means another company's project simply does not exist
    private Project find(UUID companyId, UUID projectId) {
        return projects.findByIdAndCompanyIdAndDeletedAtIsNull(projectId, companyId)
                .orElseThrow(() -> notFound("Project not found"));
    }

    private ResponseStatusException notFound(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
}
