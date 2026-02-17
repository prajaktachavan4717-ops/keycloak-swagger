//package com.example.service;
//
//import org.keycloak.OAuth2Constants;
//import org.keycloak.admin.client.Keycloak;
//import org.keycloak.admin.client.KeycloakBuilder;
//import org.keycloak.representations.idm.CredentialRepresentation;
//import org.keycloak.representations.idm.UserRepresentation;
//import org.keycloak.representations.idm.ClientRepresentation;
//import org.springframework.stereotype.Service;
//
//import java.util.Collections;
//import java.util.List;
//
//@Service
//public class KeycloakAdminService {
//
//    private final String serverUrl = "http://localhost:8080"; 
//    private final String realm = "prajakta"; 
//    private final String clientId = "admin-cli";
//    private final String username = "prajakta"; 
//    private final String password = "prajakta456";
//
//    // Helper to build Keycloak admin client
//    private Keycloak getKeycloak() {
//        return KeycloakBuilder.builder()
//                .serverUrl(serverUrl)
//                .realm("master") // admin user is in master realm
//                .grantType(OAuth2Constants.PASSWORD)
//                .clientId(clientId)
//                .username(username)
//                .password(password)
//                .build();
//    }
//
//    // Create a new user
//    public String createUser(String newUsername, String userPassword) {
//        try {
//            Keycloak keycloak = getKeycloak();
//
//            UserRepresentation user = new UserRepresentation();
//            user.setEnabled(true);
//            user.setUsername(newUsername);
//
//            // Set password
//            CredentialRepresentation credential = new CredentialRepresentation();
//            credential.setType(CredentialRepresentation.PASSWORD);
//            credential.setValue(userPassword);
//            credential.setTemporary(false);
//            user.setCredentials(Collections.singletonList(credential));
//
//            keycloak.realm(realm).users().create(user);
//
//            return "User created successfully!";
//        } catch (Exception e) {
//            e.printStackTrace(); // print full stack trace in console
//            return "Error creating user: " + e.getMessage();
//        }
//    }
//
//    // List all users in the realm
//    public List<UserRepresentation> getUsers() {
//        try {
//            Keycloak keycloak = getKeycloak();
//            return keycloak.realm(realm).users().list();
//        } catch (Exception e) {
//            e.printStackTrace(); 
//            return Collections.emptyList(); 
//        }
//    }
//    // List all clients in the realm
//    public List<ClientRepresentation> getClients() {
//        Keycloak keycloak = getKeycloak();
//        return keycloak.realm(realm).clients().findAll();
//    }
//   //create client 
//    public String createClient(String clientName) {
//        try {
//            Keycloak keycloak = getKeycloak();
//
//            ClientRepresentation client = new ClientRepresentation();
//            client.setClientId(clientName);
//            client.setEnabled(true);
//            client.setPublicClient(false);  // set false for confidential clients
//            client.setDirectAccessGrantsEnabled(true);
//
//            keycloak.realm(realm).clients().create(client);
//
//            return "Client created successfully!";
//        } catch (Exception e) {
//            e.printStackTrace();
//            return "Error creating client: " + e.getMessage();
//        }
//    }
//
//}


package com.example.service;

import org.keycloak.OAuth2Constants;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.keycloak.representations.idm.ClientRepresentation;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class KeycloakAdminService {

    private final String serverUrl = "http://localhost:8080"; 
    private final String realm = "prajakta"; 
    private final String clientId = "admin-cli";
    private final String username = "prajakta"; 
    private final String password = "prajakta456";

    private Keycloak getKeycloak() {
        return KeycloakBuilder.builder()
                .serverUrl(serverUrl)
                .realm("master") // admin user is in master realm
                .grantType(OAuth2Constants.PASSWORD)
                .clientId(clientId)
                .username(username)
                .password(password)
                .build();
    }

    public String createUser(String newUsername, String userPassword) {
        try {
            Keycloak keycloak = getKeycloak();

            UserRepresentation user = new UserRepresentation();
            user.setEnabled(true);
            user.setUsername(newUsername);

            CredentialRepresentation credential = new CredentialRepresentation();
            credential.setType(CredentialRepresentation.PASSWORD);
            credential.setValue(userPassword);
            credential.setTemporary(false);
            user.setCredentials(Collections.singletonList(credential));

            keycloak.realm(realm).users().create(user);
            return "User created successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error creating user: " + e.getMessage();
        }
    }

    public List<UserRepresentation> getUsers() {
        try {
            Keycloak keycloak = getKeycloak();
            return keycloak.realm(realm).users().list();
        } catch (Exception e) {
            e.printStackTrace(); 
            return Collections.emptyList(); 
        }
    }

    public List<ClientRepresentation> getClients() {
        Keycloak keycloak = getKeycloak();
        return keycloak.realm(realm).clients().findAll();
    }

    public String createClient(String clientName) {
        try {
            Keycloak keycloak = getKeycloak();

            ClientRepresentation client = new ClientRepresentation();
            client.setClientId(clientName);
            client.setEnabled(true);
            client.setPublicClient(false);
            client.setDirectAccessGrantsEnabled(true);

            keycloak.realm(realm).clients().create(client);

            return "Client created successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "Error creating client: " + e.getMessage();
        }
    }
}
