package com.example.inventory.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // Login success → main.html load করবে
    @GetMapping("/main")
    public String main() {
        return "main";
    }

    // Change password page - navbar থেকে নতুন tab এ open হবে
    @GetMapping("/change-password")
    public String changePassword() {
        return "change-password";
    }
}
