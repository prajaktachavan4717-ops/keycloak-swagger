//package com.example.controller;
//
//import org.springframework.security.core.Authentication;
//import org.springframework.security.oauth2.jwt.Jwt;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class UserController {
//
//    @GetMapping("/user")
//    public String getUser(Authentication authentication) {
//
//        Jwt jwt = (Jwt) authentication.getPrincipal();
//        String username = jwt.getClaim("preferred_username");
//
//        return "Logged in user: " + username;
//    }
//}

package com.example.controller;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user")
    public String getUser(@AuthenticationPrincipal Jwt jwt) {

        // Try different claims
        String username = jwt.getClaimAsString("preferred_username"); // Keycloak default
        if (username == null) {
            username = jwt.getClaimAsString("email"); // fallback to email
        }
        if (username == null) {
            username = jwt.getClaimAsString("sub"); // fallback to user id
        }

        return "Logged in user: " + username;
    }
}
