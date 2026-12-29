package com.sitecheck.company;

import java.util.UUID;

public record CompanyResponse(UUID id, String name) {

	static CompanyResponse from(Company company) {
		return new CompanyResponse(company.getId(), company.getName());
	}
}