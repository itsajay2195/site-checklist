package com.sitecheck;

import com.jayway.jsonpath.JsonPath;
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
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ProjectTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private CompanyService companyService;

	@Autowired
	private UserService userService;

	@Autowired
	private TokenService tokenService;

	private String token(String email, Role role) {
		var company = companyService.create("Project Co " + email);
		var user = userService.create(company.getId(), new CreateUserRequest("U", email, "test-pass-123", role));
		return "Bearer " + tokenService.issue(user);
	}

	private String createProject(String auth) throws Exception {
		var body = mockMvc
			.perform(post("/api/projects").header("Authorization", auth)
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"name":"Site","latitude":13.08,"longitude":80.27,"floorCount":2}"""))
			.andExpect(status().isCreated())
			.andReturn().getResponse().getContentAsString();
		return JsonPath.read(body, "$.id");
	}

	@Test
	void newProjectGetsItsOwnCopyOfTheLists() throws Exception {
		String auth = token("copy@example.com", Role.ADMIN);
		String id = createProject(auth);

		mockMvc.perform(get("/api/projects/" + id).header("Authorization", auth))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.checklists.length()").value(21))
			.andExpect(jsonPath("$.checklists[0].name").value("Client Brief & Site Information"))
			.andExpect(jsonPath("$.checklists[0].enabled").value(true))
			.andExpect(jsonPath("$.checklists[0].items.length()").value(9))
			.andExpect(jsonPath("$.checklists[0].items[0].status").value("PENDING"))
			.andExpect(jsonPath("$.checklists[7].enabled").value(false));
	}

	@Test
	void statusChangeIsSavedAndFailNeedsRemarks() throws Exception {
		String auth = token("status@example.com", Role.ADMIN);
		String id = createProject(auth);
		var detail = mockMvc.perform(get("/api/projects/" + id).header("Authorization", auth))
			.andReturn().getResponse().getContentAsString();
		String itemUrl = "/api/projects/" + id + "/items/" + JsonPath.read(detail, "$.checklists[0].items[0].id");

		mockMvc.perform(patch(itemUrl).header("Authorization", auth)
				.contentType(MediaType.APPLICATION_JSON).content("{\"status\":\"FAIL\"}"))
			.andExpect(status().isBadRequest());

		mockMvc.perform(patch(itemUrl).header("Authorization", auth)
				.contentType(MediaType.APPLICATION_JSON).content("{\"status\":\"FAIL\",\"remarks\":\"Missing\"}"))
			.andExpect(status().isOk());

		mockMvc.perform(get("/api/projects/" + id).header("Authorization", auth))
			.andExpect(jsonPath("$.checklists[0].items[0].status").value("FAIL"))
			.andExpect(jsonPath("$.checklists[0].items[0].remarks").value("Missing"));
	}

	@Test
	void anotherCompanyCannotSeeTheProject() throws Exception {
		String id = createProject(token("owner@example.com", Role.ADMIN));
		String stranger = token("stranger@example.com", Role.ADMIN);

		mockMvc.perform(get("/api/projects/" + id).header("Authorization", stranger))
			.andExpect(status().isNotFound());
		mockMvc.perform(get("/api/projects").header("Authorization", stranger))
			.andExpect(jsonPath("$.length()").value(0));
	}

	@Test
	void memberCannotCreateAProject() throws Exception {
		mockMvc.perform(post("/api/projects").header("Authorization", token("member@example.com", Role.MEMBER))
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"name\":\"Site\",\"floorCount\":1}"))
			.andExpect(status().isForbidden());
	}
}
