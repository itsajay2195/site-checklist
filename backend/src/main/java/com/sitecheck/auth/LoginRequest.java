package com.sitecheck.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;

public record LoginRequest( @NotBlank @Email @Size(max=320) String email, @NotBlank  String password) {
}