package com.sitecheck.project;

import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    public ProjectResponse create(@AuthenticationPrincipal Jwt token,
            @Valid @RequestBody CreateProjectRequest request) {
        return projectService.create(companyId(token), request);
    }

    @GetMapping
    public List<ProjectResponse> list(@AuthenticationPrincipal Jwt token) {
        return projectService.list(companyId(token));
    }

    @GetMapping("/{projectId}")
    public ProjectDetailResponse get(@AuthenticationPrincipal Jwt token, @PathVariable UUID projectId) {
        return projectService.get(companyId(token), projectId);
    }

    @PatchMapping("/{projectId}/checklists/{checklistId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ChecklistResponse updateChecklist(@AuthenticationPrincipal Jwt token, @PathVariable UUID projectId,
            @PathVariable UUID checklistId, @Valid @RequestBody UpdateChecklistRequest request) {
        return projectService.updateChecklist(companyId(token), projectId, checklistId, request.enabled());
    }

    @PatchMapping("/{projectId}/items/{itemId}")
    public ProjectItemResponse updateItem(@AuthenticationPrincipal Jwt token, @PathVariable UUID projectId,
            @PathVariable UUID itemId, @Valid @RequestBody UpdateItemRequest request) {
        return projectService.updateItem(companyId(token), UUID.fromString(token.getSubject()), projectId, itemId,
                request);
    }

    private UUID companyId(Jwt token) {
        return UUID.fromString(token.getClaimAsString("companyId"));
    }
}
