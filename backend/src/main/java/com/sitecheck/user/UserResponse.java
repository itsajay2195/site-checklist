package com.sitecheck.user;

import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Role role) {

	// the public keyword is important here because we need to make sure the function is visible outside the package. Otherwise, the function will be package-private and won't be accessible from other packages.
	public static UserResponse from(User user) {
		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
	}
}