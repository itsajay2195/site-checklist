package com.sitecheck.user;
import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController{
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)//optional
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse create(@AuthenticationPrincipal Jwt token, @Valid @RequestBody CreateUserRequest request ) {
	return UserResponse.from(userService.create(companyId(token), request));
    }

    @GetMapping
	public List<UserResponse> list(@AuthenticationPrincipal Jwt token) {
		return userService.list(companyId(token)).stream().map(UserResponse::from).toList();
	}

	// The company comes from the signed token, so a client cannot choose it
	private UUID companyId(Jwt token) {
		return UUID.fromString(token.getClaimAsString("companyId"));
	}
}
