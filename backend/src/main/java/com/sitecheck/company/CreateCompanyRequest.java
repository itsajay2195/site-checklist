package com.sitecheck.company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCompanyRequest(@NotBlank @Size(max = 200) String name) {
}