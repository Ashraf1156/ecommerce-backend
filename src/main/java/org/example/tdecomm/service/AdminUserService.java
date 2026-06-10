package org.example.tdecomm.service;

import jakarta.annotation.PostConstruct;
import org.example.tdecomm.model.AdminUser;
import org.example.tdecomm.model.PasswordResetToken;
import org.example.tdecomm.repository.AdminUserRepository;
import org.example.tdecomm.repository.PasswordResetTokenRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class AdminUserService {

    private final AdminUserRepository adminUserRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserService(AdminUserRepository adminUserRepository,
                            PasswordResetTokenRepository tokenRepository,
                            PasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.tokenRepository = tokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void initDefaultAdmin() {
        if (adminUserRepository.count() == 0) {
            AdminUser defaultAdmin = new AdminUser(
                    "admin",
                    "mdashrahussain1156@gmail.com", // Default email
                    passwordEncoder.encode("password123")
            );
            adminUserRepository.save(defaultAdmin);
        }
    }

    public boolean authenticate(String usernameOrEmail, String rawPassword) {
        Optional<AdminUser> adminOpt = adminUserRepository.findByUsername(usernameOrEmail);
        if (adminOpt.isEmpty()) {
            adminOpt = adminUserRepository.findByEmail(usernameOrEmail);
        }
        
        if (adminOpt.isPresent()) {
            return passwordEncoder.matches(rawPassword, adminOpt.get().getPasswordHash());
        }
        return false;
    }

    @Transactional
    public String createPasswordResetTokenForEmail(String email) {
        Optional<AdminUser> adminOpt = adminUserRepository.findByEmail(email);
        if (adminOpt.isEmpty()) {
            return null; // Don't reveal if email exists or not via typical error messages, but here we can just return null
        }

        AdminUser user = adminOpt.get();
        String tokenString = UUID.randomUUID().toString();

        Optional<PasswordResetToken> existingOpt = tokenRepository.findByAdminUser(user);
        PasswordResetToken resetToken;
        if (existingOpt.isPresent()) {
            resetToken = existingOpt.get();
            resetToken.setToken(tokenString);
            resetToken.setExpiryDate(LocalDateTime.now().plusHours(1));
        } else {
            resetToken = new PasswordResetToken(tokenString, user);
        }
        
        tokenRepository.save(resetToken);

        return tokenString;
    }

    @Transactional
    public boolean resetPassword(String token, String newPassword) {
        Optional<PasswordResetToken> resetTokenOpt = tokenRepository.findByToken(token);
        
        if (resetTokenOpt.isEmpty()) {
            return false;
        }

        PasswordResetToken resetToken = resetTokenOpt.get();
        if (resetToken.isExpired()) {
            tokenRepository.delete(resetToken);
            return false;
        }

        AdminUser user = resetToken.getAdminUser();
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        adminUserRepository.save(user);

        // Invalidate token after use
        tokenRepository.delete(resetToken);
        return true;
    }
}
