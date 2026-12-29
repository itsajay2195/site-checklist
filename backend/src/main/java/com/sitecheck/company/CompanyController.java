package com.sitecheck.company;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

	private final CompanyService companyService;

	public CompanyController(CompanyService companyService) {
		this.companyService = companyService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public CompanyResponse create(@Valid @RequestBody CreateCompanyRequest request) {
		return CompanyResponse.from(companyService.create(request.name()));
	}

	@GetMapping
	public List<CompanyResponse> list() {
		return companyService.list().stream().map(CompanyResponse::from).toList();
	}
}