package com.sitecheck.project;

import jakarta.validation.constraints.NotNull;

public record UpdateChecklistRequest(@NotNull Boolean enabled) {
}
