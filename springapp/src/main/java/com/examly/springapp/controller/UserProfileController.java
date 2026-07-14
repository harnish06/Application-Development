package com.examly.springapp.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/profile")
@Tag(name = "User Profile", description = "Protected endpoints for user profile (requires JWT authentication)")
public class UserProfileController {

	@GetMapping
	@PreAuthorize("isAuthenticated()")
	@Operation(summary = "Get User Profile", description = "Returns the profile of the authenticated user. Requires valid JWT token.")
	@SecurityRequirement(name = "bearerAuth")
	public Map<String, Object> getUserProfile(Authentication authentication) {
		Map<String, Object> profile = new HashMap<>();
		profile.put("email", authentication.getName());
		profile.put("authenticated", authentication.isAuthenticated());
		profile.put("authorities", authentication.getAuthorities().stream()
			.map(auth -> auth.getAuthority())
			.toList());
		return profile;
	}

	@GetMapping("/status")
	@PreAuthorize("isAuthenticated()")
	@Operation(summary = "Check Authentication Status", description = "Returns current authentication status. Requires valid JWT token.")
	@SecurityRequirement(name = "bearerAuth")
	public Map<String, Object> getStatus(Authentication authentication) {
		Map<String, Object> status = new HashMap<>();
		status.put("status", "authenticated");
		status.put("user", authentication.getName());
		status.put("timestamp", System.currentTimeMillis());
		return status;
	}
}
