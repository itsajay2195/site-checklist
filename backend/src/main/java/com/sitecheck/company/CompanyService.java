package com.sitecheck.company;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompanyService {

	private final CompanyRepository companyRepository;

	public CompanyService(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	@Transactional
	public Company create(String name) {
		Company company = new Company(name.trim());
		return companyRepository.save(company);
	}

	@Transactional(readOnly = true)
	public List<Company> list() {
		return companyRepository.findByDeletedAtIsNullOrderByName();
	}
}