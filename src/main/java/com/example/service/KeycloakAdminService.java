package com.example.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.security.oauth2.jwt.Jwt;
import com.example.dto.UserResponse;

@Service
public class KeycloakAdminService {

	@Value("${keycloak.server-url}")
	private String serverUrl;

	@Value("${keycloak.realm}")
	private String realm;

	@Value("${keycloak.admin.username}")
	private String username;

	@Value("${keycloak.admin.password}")
	private String password;

	@Value("${keycloak.client-id}")
	private String clientId;

	private final RestTemplate restTemplate = new RestTemplate();

	// ================= TOKEN =================

	private String getAdminToken() {

		try {

			String tokenUrl = serverUrl + "/realms/master/protocol/openid-connect/token";

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

			String body = "grant_type=password" + "&client_id=" + clientId + "&username=" + username + "&password="
					+ password;

			HttpEntity<String> request = new HttpEntity<>(body, headers);

			ResponseEntity<String> response = restTemplate.postForEntity(tokenUrl, request, String.class);

			ObjectMapper mapper = new ObjectMapper();
			JsonNode jsonNode = mapper.readTree(response.getBody());

			return jsonNode.get("access_token").asText();

		} catch (Exception e) {
			throw new RuntimeException("Failed to get admin token: " + e.getMessage());
		}
	}

	// ================= USERS =================

	public List<UserResponse> getUsers() {

		String url = serverUrl + "/admin/realms/" + realm + "/users";

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());

		HttpEntity<String> entity = new HttpEntity<>(headers);

		ResponseEntity<List> response = restTemplate.exchange(url, HttpMethod.GET, entity, List.class);

		List<Map<String, Object>> users = response.getBody();

		return users.stream()
				.map(user -> new UserResponse((String) user.get("id"), (String) user.get("username"),
						(String) user.getOrDefault("email", ""), (String) user.getOrDefault("firstName", ""),
						(String) user.getOrDefault("lastName", "")))
				.collect(Collectors.toList());
	}

	public Object createUser(String username, String password) {

		String url = serverUrl + "/admin/realms/" + realm + "/users";

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, Object> user = new HashMap<>();
		user.put("username", username);
		user.put("enabled", true);

		Map<String, Object> credential = new HashMap<>();
		credential.put("type", "password");
		credential.put("value", password);
		credential.put("temporary", false);

		user.put("credentials", List.of(credential));

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(user, headers);

		restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

		return "User created successfully";
	}

	public Object updateUser(String userId, String newUsername) {

		String url = serverUrl + "/admin/realms/" + realm + "/users/" + userId;

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, Object> user = new HashMap<>();
		user.put("username", newUsername);

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(user, headers);

		restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);

		return "User updated successfully";
	}

	public Object deleteUser(String id) {

		String url = serverUrl + "/admin/realms/" + realm + "/users/" + id;

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());

		HttpEntity<String> entity = new HttpEntity<>(headers);

		restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);

		return "User deleted successfully";
	}

	// ================= CLIENTS =================

	public Object getClients() {

		String url = serverUrl + "/admin/realms/" + realm + "/clients";

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());

		HttpEntity<String> entity = new HttpEntity<>(headers);

		return restTemplate.exchange(url, HttpMethod.GET, entity, Object.class).getBody();
	}

	public Object createClient(String clientName) {

		String url = serverUrl + "/admin/realms/" + realm + "/clients";

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, Object> client = new HashMap<>();
		client.put("clientId", clientName);
		client.put("enabled", true);
		client.put("publicClient", true);

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(client, headers);

		restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

		return "Client created successfully";
	}

	public Object updateClient(String clientId, String newName) {

		String url = serverUrl + "/admin/realms/" + realm + "/clients/" + clientId;

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());
		headers.setContentType(MediaType.APPLICATION_JSON);

		Map<String, Object> client = new HashMap<>();
		client.put("clientId", newName);

		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(client, headers);

		restTemplate.exchange(url, HttpMethod.PUT, entity, String.class);

		return "Client updated successfully";
	}

	public Object deleteClient(String clientId) {

		String url = serverUrl + "/admin/realms/" + realm + "/clients/" + clientId;

		HttpHeaders headers = new HttpHeaders();
		headers.setBearerAuth(getAdminToken());

		HttpEntity<String> entity = new HttpEntity<>(headers);

		restTemplate.exchange(url, HttpMethod.DELETE, entity, String.class);

		return "Client deleted successfully";
	}

	public UserResponse getLoggedInUser(Jwt jwt) {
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
			username = jwt.getClaimAsString("upn"); // Microsoft username
			firstName = jwt.getClaimAsString("given_name");
			lastName = jwt.getClaimAsString("family_name");
			if (email == null) {
				email = jwt.getClaimAsString("email");
			}
		}

		return new UserResponse(id, username, email, firstName, lastName);
	}
}