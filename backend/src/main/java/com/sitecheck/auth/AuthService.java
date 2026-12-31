package com.sitecheck.auth;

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


@Service
public class AuthService{
    private final CompanyService companyService;
    private final UserService userService;

    public AuthService(CompanyService companyService, UserService userService) {
        this.companyService = companyService;
        this.userService = userService;
    }

    @Transactional
    public RegisterResponse createCompanyAndUser(RegisterRequest request) {
        Company company = companyService.create(request.companyName());
        CreateUserRequest userRequest = new CreateUserRequest(
		request.name(), request.email(), request.password(), Role.ADMIN);
        User user = userService.create(company.getId(), userRequest);
        return RegisterResponse.of(CompanyResponse.from(company), UserResponse.from(user));
    }
}