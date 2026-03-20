package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.constants.AppConstants;
import com.example.service.KeycloakAdminService;

@RestController
@RequestMapping(AppConstants.API_BASE + AppConstants.KEYCLOAK_BASE)
public class KeycloakController {

	private final KeycloakAdminService service;

	public KeycloakController(KeycloakAdminService service) {
		this.service = service;
	}

	// ================= USERS =================

	// 1 GET USERS
	@GetMapping(AppConstants.USERS)
	public ResponseEntity<Object> listUsers() {
		return ResponseEntity.ok(service.getUsers());
	}

	// 2 CREATE USER
	@PostMapping(AppConstants.USERS)
	public ResponseEntity<Object> createUser(@RequestParam String username,
			@RequestParam(defaultValue = "user123") String password) {

		return ResponseEntity.ok(service.createUser(username, password));
	}

	// 3 UPDATE USER
	@PutMapping(AppConstants.USERS + "/{userId}/{newUsername}")
	public ResponseEntity<Object> updateUser(@PathVariable String userId, @PathVariable String newUsername) {

		return ResponseEntity.ok(service.updateUser(userId, newUsername));
	}

	// 4 DELETE USER
	@DeleteMapping(AppConstants.USERS + AppConstants.USER_ID)
	public ResponseEntity<Object> deleteUser(@PathVariable String id) {

		return ResponseEntity.ok(service.deleteUser(id));
	}

	// ================= CLIENTS =================

	// 5 GET CLIENTS
	@GetMapping(AppConstants.CLIENTS)
	public ResponseEntity<Object> listClients() {
		return ResponseEntity.ok(service.getClients());
	}

	// 6 CREATE CLIENT
	@PostMapping(AppConstants.CLIENTS)
	public ResponseEntity<Object> createClient(@RequestParam String clientName) {

		return ResponseEntity.ok(service.createClient(clientName));
	}

	// 7 UPDATE CLIENT
	@PutMapping(AppConstants.CLIENTS + "/{clientId}/{newName}")
	public ResponseEntity<Object> updateClient(@PathVariable String clientId, @PathVariable String newName) {

		return ResponseEntity.ok(service.updateClient(clientId, newName));
	}

	// 8 DELETE CLIENT
	@DeleteMapping(AppConstants.CLIENTS + "/{clientId}")
	public ResponseEntity<Object> deleteClient(@PathVariable String clientId) {

		return ResponseEntity.ok(service.deleteClient(clientId));
	}
}