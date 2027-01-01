package com.sitecheck.project;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateItemRequest(
        @NotNull ItemStatus status,
        @Size(max = 2000) String remarks) {
}
