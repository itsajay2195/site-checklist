package com.sitecheck.template;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TemplateService {

    private final ChecklistTemplateRepository checklistTemplateRepository;

    public TemplateService(ChecklistTemplateRepository checklistTemplateRepository) {
        this.checklistTemplateRepository = checklistTemplateRepository;
    }

    // standard lists plus this company's own
    @Transactional(readOnly = true)
    public List<TemplateResponse> list(UUID companyId) {
        return checklistTemplateRepository.findVisibleTo(companyId).stream()
                .map(TemplateResponse::from)
                .toList();
    }

    // used when a new project copies the lists
    @Transactional(readOnly = true)
    public List<ChecklistTemplate> visibleTo(UUID companyId) {
        return checklistTemplateRepository.findVisibleTo(companyId);
    }
}
