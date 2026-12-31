package com.sitecheck.auth;

import com.sitecheck.user.UserResponse;

public record LoginResponse(
        String token,
        UserResponse user) {
}