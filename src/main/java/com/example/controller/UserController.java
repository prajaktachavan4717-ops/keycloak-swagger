package com.example.controller;

import com.example.dto.UserResponse;
import com.example.service.KeycloakAdminService;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@GetMapping
	public UserResponse getUser(@AuthenticationPrincipal Jwt jwt) {
		String issuer = jwt.getIssuer().toString().toLowerCase();

		String username = jwt.getClaimAsString("preferred_username");
		String email = jwt.getClaimAsString("email");
		String firstName = jwt.getClaimAsString("given_name");
		String lastName = jwt.getClaimAsString("family_name");
		String id = jwt.getSubject();

		if (issuer.contains("google")) {
			username = jwt.getClaimAsString("email");
			firstName = jwt.getClaimAsString("given_name");
			lastName = jwt.getClaimAsString("family_name");
		} else if (issuer.contains("microsoft") || issuer.contains("live") || issuer.contains("azure")) {
			username = jwt.getClaimAsString("upn");
			firstName = jwt.getClaimAsString("given_name");
			lastName = jwt.getClaimAsString("family_name");
			if (email == null) {
				email = jwt.getClaimAsString("email");
			}
		}

		return new UserResponse(id, username, email, firstName, lastName);
	}
}