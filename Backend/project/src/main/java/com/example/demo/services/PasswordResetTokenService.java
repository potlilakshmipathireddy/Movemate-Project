package com.example.demo.services;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.entity.PasswordResetToken;
import com.example.demo.entity.UserInfo;
import com.example.demo.repository.PasswordResetTokenRepository;
import com.example.demo.repository.UserInfoRepository;

import jakarta.transaction.Transactional;

@Service
public class PasswordResetTokenService {

    // Password Reset Token expires in 15 minutes
    private final long passwordResetTokenDuration = 15 * 60 * 1000;

    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final UserInfoRepository userInfoRepository;

    public PasswordResetTokenService(
            PasswordResetTokenRepository passwordResetTokenRepository,
            UserInfoRepository userInfoRepository) {

        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.userInfoRepository = userInfoRepository;
    }

    // Create Password Reset Token
    public PasswordResetToken createPasswordResetToken(String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Delete old reset token if exists
        passwordResetTokenRepository.findByUser(user)
                .ifPresent(token -> passwordResetTokenRepository.delete(token));

        PasswordResetToken passwordResetToken = new PasswordResetToken();

        passwordResetToken.setUser(user);

        passwordResetToken.setToken(UUID.randomUUID().toString());

        passwordResetToken.setExpiryDate(
                Instant.now().plusMillis(passwordResetTokenDuration)
        );

        return passwordResetTokenRepository.save(passwordResetToken);
    }

    // Find Token
    public Optional<PasswordResetToken> findByToken(String token) {
        return passwordResetTokenRepository.findByToken(token);
    }

    // Verify Expiry
    public PasswordResetToken verifyExpiration(PasswordResetToken token) {

        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {

            passwordResetTokenRepository.delete(token);

            throw new RuntimeException("Password Reset Token Expired.");
        }

        return token;
    }

    // Delete Token By User
    @Transactional
    public void deleteByUser(UserInfo user) {
        passwordResetTokenRepository.deleteByuser(user);
    }
}