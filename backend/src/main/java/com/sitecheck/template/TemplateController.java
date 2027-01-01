package com.sitecheck.template;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/templates")
public class TemplateController {
    private final TemplateService templateService;

    public TemplateController(TemplateService templateService){
        this.templateService = templateService;
    }


    private UUID companyId(Jwt token) {
    return UUID.fromString(token.getClaimAsString("companyId"));
}

    @GetMapping
	public List<TemplateResponse> list(@AuthenticationPrincipal Jwt token) {
		return templateService.list(companyId(token));
	}
}