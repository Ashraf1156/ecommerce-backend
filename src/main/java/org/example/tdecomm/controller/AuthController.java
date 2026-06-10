package org.example.tdecomm.controller;

import org.example.tdecomm.config.JwtUtils;
import org.example.tdecomm.service.AdminUserService;
import org.example.tdecomm.service.EmailService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtUtils jwtUtils;
    private final AdminUserService adminUserService;
    private final EmailService emailService;

    public AuthController(JwtUtils jwtUtils, AdminUserService adminUserService, EmailService emailService) {
        this.jwtUtils = jwtUtils;
        this.adminUserService = adminUserService;
        this.emailService = emailService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> authenticateAdmin(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");

        if (adminUserService.authenticate(username, password)) {
            String token = io.jsonwebtoken.Jwts.builder()
                    .subject(username)
                    .issuedAt(new java.util.Date())
                    .expiration(new java.util.Date(System.currentTimeMillis() + 86400000)) // 24 Hours
                    .signWith(io.jsonwebtoken.security.Keys.hmacShaKeyFor(
                            "9a4f2c8d3e1b7a6f5c8d2e1b4a7f6e3d2c1b5a8f9e0d3c2b1a4f5e6d7c8b9a0f".getBytes(java.nio.charset.StandardCharsets.UTF_8)
                    ))
                    .compact();

            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("message", "Invalid administrative credentials."));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        System.out.println("\n\n--- DEBUG: Received forgot-password request for email: '" + email + "' ---");
        
        if (email == null || email.isBlank()) {
            System.out.println("DEBUG: Email was null or blank");
            return ResponseEntity.badRequest().body(Map.of("error", "Email is required."));
        }

        String token = adminUserService.createPasswordResetTokenForEmail(email);
        System.out.println("DEBUG: Generated token: " + token);
        
        if (token != null) {
            System.out.println("DEBUG: Sending email via EmailService...");
            // Usually we'd read base url from config
            String resetLink = "http://localhost:5174/admin/reset-password?token=" + token;
            try {
                emailService.sendPasswordResetEmail(email, resetLink);
                System.out.println("DEBUG: Email sent successfully!");
            } catch (Exception e) {
                System.out.println("DEBUG: Exception while sending email: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("DEBUG: Token was null, which means adminOpt.isEmpty() was true in the service. The email wasn't found in the database!");
        }
        
        // Always return success to prevent email enumeration
        return ResponseEntity.ok(Map.of("message", "If that email exists, a password reset link has been sent."));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        String newPassword = request.get("newPassword");

        if (token == null || newPassword == null) {
            return ResponseEntity.badRequest().body(Map.of("error", "Token and newPassword are required."));
        }

        if (adminUserService.resetPassword(token, newPassword)) {
            return ResponseEntity.ok(Map.of("message", "Password has been successfully reset."));
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Invalid or expired token."));
    }
}