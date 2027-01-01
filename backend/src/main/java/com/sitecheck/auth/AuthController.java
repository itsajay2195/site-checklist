package com.sitecheck.auth;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;
	private final String setupKey;

	public AuthController(AuthService authService, @Value("${setup.key}") String setupKey) {
		this.authService = authService;
		this.setupKey = setupKey;
	}

	@PostMapping("/register")
	@ResponseStatus(HttpStatus.CREATED)
	public RegisterResponse register(@RequestHeader(value = "X-Setup-Key", required = false) String key,@Valid @RequestBody RegisterRequest request) {
		if (setupKey.isBlank() || !setupKey.equals(key)) {
			throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Registration is not allowed");
		}	
		return authService.createCompanyAndUser(request);
	}

	@PostMapping("/login")
	@ResponseStatus(HttpStatus.OK)
	public LoginResponse login(@Valid @RequestBody LoginRequest request) {
		return authService.login(request);
	}
}
