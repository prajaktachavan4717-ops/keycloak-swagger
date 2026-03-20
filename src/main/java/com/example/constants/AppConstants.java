package com.example.constants;

public final class AppConstants {

	// ===== Base Paths =====
	public static final String API_BASE = "/api";
	public static final String KEYCLOAK_BASE = "/keycloak";
	public static final String USER_BASE = "/user";

	// ===== Keycloak Endpoints =====
	public static final String USERS = "/users";
	public static final String CLIENTS = "/clients";
	public static final String USER_ID = "/{id}";

	public static final String UPDATE_USER = "/update-user/{userId}/{newUsername}";
	public static final String UPDATE_CLIENT = "/update-client/{clientId}/{newName}";
	public static final String DELETE_CLIENT = "/delete-client/{clientId}";

	// ===== JWT Claims =====
	public static final String CLAIM_USERNAME = "preferred_username";
	public static final String CLAIM_EMAIL = "email";
	public static final String CLAIM_SUB = "sub";

	// ===== Messages =====
	public static final String LOGGED_IN_USER = "Logged in user: ";
	public static final String USER_CREATED = "User created successfully";
	public static final String USER_DELETED = "User deleted successfully!";
	public static final String USER_UPDATED = "User updated successfully!";
	public static final String CLIENT_CREATED = "Client created successfully";
	public static final String CLIENT_UPDATED = "Client updated successfully!";
	public static final String CLIENT_DELETED = "Client deleted successfully!";

	private AppConstants() {
	}
}