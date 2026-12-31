package com.sitecheck.auth;
import com.sitecheck.company.CompanyResponse;
import com.sitecheck.user.UserResponse;

public record RegisterResponse(CompanyResponse company, UserResponse user) {
    public static RegisterResponse of(CompanyResponse company, UserResponse user) {
        return new RegisterResponse(company, user);
    }
}