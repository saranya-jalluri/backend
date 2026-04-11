package com.klu.controller;

import com.klu.entity.User;
import com.klu.repository.UserRepository;
import com.klu.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private EmailService emailService;

    @PostMapping("/signup")
    public String signup(@RequestBody User user) {

        // 🔐 Generate password
        String password = UUID.randomUUID().toString().substring(0, 8);

        user.setPassword(password);
        repo.save(user);

        // ✅ SAFE EMAIL (won’t crash)
        try {
            emailService.sendPassword(user.getEmail(), password);
        } catch (Exception e) {
            System.out.println("Email failed: " + e.getMessage());
        }

        return "User created. Password sent to email (if configured)";
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return repo.findByEmailAndPassword(user.getEmail(), user.getPassword())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    }
}