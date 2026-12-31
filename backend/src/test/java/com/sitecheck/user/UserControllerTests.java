package com.sitecheck.user;

import java.util.UUID;

import com.sitecheck.auth.SecurityConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.JwtRequestPostProcessor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
class UserControllerTests {

	private static final UUID COMPANY_ID = UUID.randomUUID();

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private UserService userService;

	@MockitoBean
	private JwtDecoder jwtDecoder;

	// Pretends a user with this role is logged in
	private JwtRequestPostProcessor loggedInAs(Role role) {
		return jwt()
			.jwt(token -> token.claim("companyId", COMPANY_ID.toString()))
			.authorities(new SimpleGrantedAuthority("ROLE_" + role.name()));
	}

	@Test
	void listsOnlyTheCompanyFromTheToken() throws Exception {
		mockMvc.perform(get("/api/users").with(loggedInAs(Role.MEMBER)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(0));

		verify(userService).list(COMPANY_ID);
	}

	@Test
	void rejectsRequestWithoutLogin() throws Exception {
		mockMvc.perform(get("/api/users"))
			.andExpect(status().isUnauthorized());

		verifyNoInteractions(userService);
	}

	@Test
	void memberCannotAddUsers() throws Exception {
		mockMvc.perform(post("/api/users").with(loggedInAs(Role.MEMBER))
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":"Test","email":"test@example.com","password":"test-pass-123","role":"MEMBER"}
						"""))
			.andExpect(status().isForbidden());

		verifyNoInteractions(userService);
	}

	@Test
	void rejectsInvalidEmail() throws Exception {
		mockMvc.perform(post("/api/users").with(loggedInAs(Role.ADMIN))
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":"Test","email":"invalid-email","password":"test-pass-123","role":"MEMBER"}
						"""))
			.andExpect(status().isBadRequest());

		verifyNoInteractions(userService);
	}

}
