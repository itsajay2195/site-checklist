package com.sitecheck.company;

import java.util.UUID;

public record CompanyResponse(UUID id, String name) {

	// the public keyword is important here because we need to make sure the function is visible outside the package. Otherwise, the function will be package-private and won't be accessible from other packages.
	public static CompanyResponse from(Company company) {
		return new CompanyResponse(company.getId(), company.getName());
	}
}	