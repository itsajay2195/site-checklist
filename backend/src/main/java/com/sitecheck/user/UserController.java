package com.sitecheck.user;
import java.util.List;
import java.util.UUID;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/companies/{companyId}/users")
public class UserController{
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)//optional
    public UserResponse create(@PathVariable UUID companyId, @Valid @RequestBody CreateUserRequest request ) {
	return UserResponse.from(userService.create(companyId, request));
    }

    @GetMapping
	public List<UserResponse> list(@PathVariable UUID companyId) {
		return userService.list(companyId).stream().map(UserResponse::from).toList();
	}
}