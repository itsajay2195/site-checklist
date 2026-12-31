package com.sitecheck;

import com.sitecheck.auth.AuthService;
import com.sitecheck.auth.RegisterRequest;
import com.sitecheck.company.CompanyService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.web.server.ResponseStatusException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class RegisterTests {

	@Autowired
	private AuthService authService;

	@Autowired
	private CompanyService companyService;

	@Test
	void duplicateEmailAlsoUndoesTheNewCompany() {
		authService.createCompanyAndUser(
				new RegisterRequest("First Co", "Admin", "same@example.com", "test-pass-123"));

		assertThatThrownBy(() -> authService.createCompanyAndUser(
				new RegisterRequest("Second Co", "Admin", "same@example.com", "test-pass-123")))
			.isInstanceOf(ResponseStatusException.class);

		assertThat(companyService.list()).extracting("name").containsExactly("First Co");
	}

}
