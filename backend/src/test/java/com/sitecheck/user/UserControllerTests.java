

package com.sitecheck.user;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
@WebMvcTest(UserController.class)
class UserControllerTests {

	@Autowired
	private MockMvc mockMvc;

    @MockitoBean
	private UserService userService;

    @Test
    void listUsers() throws Exception{
        mockMvc.perform(get("/api/companies/{companyId}/users", "512289b5-43fd-49aa-b4d1-ffc039c13055"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
	void rejectsInvalidEmail() throws Exception {
		mockMvc.perform(post("/api/companies/{companyId}/users", "512289b5-43fd-49aa-b4d1-ffc039c13055")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
				{"name":"Test","email":"invalid-email","password":"test-pass-123","role":"MEMBER"}
				"""))
				.andExpect(status().isBadRequest());

		verifyNoInteractions(userService);
    }


    @Test
void rejectsMalformedCompanyId() throws Exception {
	mockMvc.perform(post("/api/companies/{companyId}/users", "0000000")
					.contentType(MediaType.APPLICATION_JSON)
					.content("""
							{"name":"Test","email":"test@example.com","password":"test-pass-123","role":"MEMBER"}
							"""))
			.andExpect(status().isBadRequest());

	verifyNoInteractions(userService);
}

}
