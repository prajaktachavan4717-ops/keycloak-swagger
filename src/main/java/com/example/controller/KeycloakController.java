//package com.example.controller;
//
//import com.example.service.KeycloakAdminService;
//import org.keycloak.representations.idm.UserRepresentation;
//import org.keycloak.representations.idm.ClientRepresentation;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//
//
//@RestController
//@RequestMapping("/api/keycloak")
//public class KeycloakController {
//
//    private final KeycloakAdminService service;
//
//    public KeycloakController(KeycloakAdminService service) {
//        this.service = service;
//    }
//
//    // Create a new user
//    @PostMapping("/users")
//    public ResponseEntity<String> createUser(@RequestParam String username,
//                                             @RequestParam(defaultValue = "user123") String password) {
//        String result = service.createUser(username, password);
//        if (result.startsWith("Error")) {
//            return ResponseEntity.status(500).body(result);
//        }
//        return ResponseEntity.ok(result);
//    }
//
// 
// // Create a new client
// @PostMapping("/clients")
// public ResponseEntity<String> createClient(@RequestParam String clientName) {
//     String result = service.createClient(clientName);
//     if (result.startsWith("Error")) {
//         return ResponseEntity.status(500).body(result);
//     }
//     return ResponseEntity.ok(result);
// }
// 
//    // List all users
//    @GetMapping("/users")
//    public ResponseEntity<List<UserRepresentation>> listUsers() {
//        return ResponseEntity.ok(service.getUsers());
//    }
//
//    // List all clients
//    @GetMapping("/clients")
//    public ResponseEntity<List<ClientRepresentation>> listClients() {
//        return ResponseEntity.ok(service.getClients());
//    }
//}

package com.example.controller;

import com.example.service.KeycloakAdminService;
import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.representations.idm.ClientRepresentation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/keycloak")
public class KeycloakController {

    private final KeycloakAdminService service;

    public KeycloakController(KeycloakAdminService service) {
        this.service = service;
    }

    // Create a new user
    @PostMapping("/users")
    public ResponseEntity<String> createUser(@RequestParam String username,
                                             @RequestParam(defaultValue = "user123") String password) {
        String result = service.createUser(username, password);
        if (result.startsWith("Error")) {
            return ResponseEntity.status(500).body(result);
        }
        return ResponseEntity.ok(result);
    }

    // List all users
    @GetMapping("/users")
    public ResponseEntity<List<UserRepresentation>> listUsers() {
        return ResponseEntity.ok(service.getUsers());
    }

    // Create a new client
    @PostMapping("/clients")
    public ResponseEntity<String> createClient(@RequestParam String clientName) {
        String result = service.createClient(clientName);
        if (result.startsWith("Error")) {
            return ResponseEntity.status(500).body(result);
        }
        return ResponseEntity.ok(result);
    }

    // List all clients
    @GetMapping("/clients")
    public ResponseEntity<List<ClientRepresentation>> listClients() {
        return ResponseEntity.ok(service.getClients());
    }
}
