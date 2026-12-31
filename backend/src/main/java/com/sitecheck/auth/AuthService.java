package com.sitecheck.auth;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.sitecheck.company.Company;
import com.sitecheck.company.CompanyResponse;
import com.sitecheck.company.CompanyService;
import com.sitecheck.user.CreateUserRequest;
import com.sitecheck.user.Role;
import com.sitecheck.user.User;
import com.sitecheck.user.UserResponse;
import com.sitecheck.user.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;


@Service
public class AuthService{
    private final CompanyService companyService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;


    public AuthService(CompanyService companyService, UserService userService, PasswordEncoder passwordEncoder, TokenService tokenService) {
        this.companyService = companyService;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;

    }

    //below user for new user registration and company creation
    @Transactional
    public RegisterResponse createCompanyAndUser(RegisterRequest request) {
        Company company = companyService.create(request.companyName());
        CreateUserRequest userRequest = new CreateUserRequest(
		request.name(), request.email(), request.password(), Role.ADMIN);
        User user = userService.create(company.getId(), userRequest);
        return RegisterResponse.of(CompanyResponse.from(company), UserResponse.from(user));
    }

    //below user for existing company login
    public LoginResponse login(LoginRequest request) {
        User user = userService.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong email or password"));
        
        // compares the paswd forom the db and the request
        if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Wrong email or password");
        }

        String token = tokenService.issue(user);
        return new LoginResponse(token, UserResponse.from(user));
    }

}