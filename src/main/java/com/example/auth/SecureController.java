package com.example.auth;

import org.springframework.web.bind.annotation.*;

@RestController
public class SecureController {

    @GetMapping("/admin/add")
    public String add() {
        return "Admin added employee";
    }

    @GetMapping("/admin/delete")
    public String delete() {
        return "Admin deleted employee";
    }

    @GetMapping("/employee/profile")
    public String profile() {
        return "Employee profile data";
    }
}