package com.sitecheck.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;

public record RegisterRequest(@NotBlank @Size(max = 200) String companyName,@NotBlank @Size(max=200) String name, @NotBlank @Email @Size(max=320) String email, @NotBlank @Size(min=8, max=36) String password) {
}