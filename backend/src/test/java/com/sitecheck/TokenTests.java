package com.sitecheck;

import com.sitecheck.auth.TokenService;
import com.sitecheck.company.CompanyService;
import com.sitecheck.user.CreateUserRequest;
import com.sitecheck.user.Role;
import com.sitecheck.user.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class TokenTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private UserService userService;

	@Autowired
	private TokenService tokenService;

	@Test
	void tokenShowsOnlyItsOwnCompanysUsers() throws Exception {
		var ours = companyService.create("Token Co");
		var theirs = companyService.create("Other Co");
		var admin = userService.create(ours.getId(),
				new CreateUserRequest("Ours", "ours@example.com", "test-pass-123", Role.ADMIN));
		userService.create(theirs.getId(),
				new CreateUserRequest("Theirs", "theirs@example.com", "test-pass-123", Role.ADMIN));

		mockMvc.perform(get("/api/users").header("Authorization", "Bearer " + tokenService.issue(admin)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(1))
			.andExpect(jsonPath("$[0].email").value("ours@example.com"));
	}

	@Test
	void rejectsAMadeUpToken() throws Exception {
		mockMvc.perform(get("/api/users").header("Authorization", "Bearer not-a-real-token"))
			.andExpect(status().isUnauthorized());
	}

}
