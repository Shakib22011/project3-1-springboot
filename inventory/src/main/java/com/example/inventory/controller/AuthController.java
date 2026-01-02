package com.example.inventory.controller;

import com.example.inventory.entity.Admin;
import com.example.inventory.service.AdminService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AdminService adminService;

    public AuthController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/profile")
    public Admin profile(Authentication authentication) {
        String email = authentication.getName(); // logged-in user
        return adminService.getProfile(email)
                .orElseThrow(() -> new RuntimeException("Admin not found"));
    }

    @PutMapping("/change-password")
    public String changePassword(Authentication authentication,
                                 @RequestParam String oldPassword,
                                 @RequestParam String newPassword) {
        String email = authentication.getName();
        return adminService.changePassword(email, oldPassword, newPassword);
    }
}

