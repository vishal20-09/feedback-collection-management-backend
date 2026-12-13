
package com.feedback.collectionmanagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    // Get currently authenticated user
    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(
            Authentication authentication) {

        Map<String, Object> response = new HashMap<>();

        response.put("message", "Authentication successful");
        response.put("email", authentication.getName());
        response.put("authorities", authentication.getAuthorities());

        return response;
    }
}
