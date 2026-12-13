package com.feedback.collectionmanagement.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/check")
    public Map<String, String> checkAdminAccess() {

        Map<String, String> response = new HashMap<>();

        response.put("message", "Admin access granted");
        response.put("role", "ADMIN");

        return response;
    }
}