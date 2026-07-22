package com.example.demo.services;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.entity.EmailVerificationToken;
import com.example.demo.entity.UserInfo;
import com.example.demo.repository.EmailVerificationTokenRepository;
import com.example.demo.repository.UserInfoRepository;

@Service
public class EmailVerificationService {

    private final long verificationTokenDuration = 24;

    private final EmailVerificationTokenRepository emailVerificationTokenRepository;
    private final UserInfoRepository userInfoRepository;

    public EmailVerificationService(
            EmailVerificationTokenRepository emailVerificationTokenRepository,
            UserInfoRepository userInfoRepository) {

        this.emailVerificationTokenRepository = emailVerificationTokenRepository;
        this.userInfoRepository = userInfoRepository;
    }

    // Create Verification Token
    public EmailVerificationToken createVerificationToken(String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        EmailVerificationToken token = new EmailVerificationToken();

        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(LocalDateTime.now().plusHours(verificationTokenDuration));

        return emailVerificationTokenRepository.save(token);
    }

    // Find Token
    public Optional<EmailVerificationToken> findByToken(String token) {
        return emailVerificationTokenRepository.findByToken(token);
    }

    // Verify Token (FIXED TO PREVENT DOUBLE-CALL CRASHES)
    public String verifyToken(String token) {

        // 1. Try to find the token
        Optional<EmailVerificationToken> tokenOpt = emailVerificationTokenRepository.findByToken(token);

        // 2. If token is missing, check if it was just processed (Idempotency Check)
        if (tokenOpt.isEmpty()) {
            // Since we can't find the token, we can't look up the user directly from it.
            // Returning a generic message avoids crashing your backend console logs.
            return "Verification completed or link is invalid.";
        }

        EmailVerificationToken verificationToken = tokenOpt.get();

        // 3. Check if token expired
        if (verificationToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            emailVerificationTokenRepository.delete(verificationToken);
            throw new RuntimeException("Verification Token Expired");
        }

        UserInfo user = verificationToken.getUser();

        // 4. Update user status
        user.setEnabled(true);
        userInfoRepository.save(user);

        // 5. Delete token so it can't be reused maliciously later
        emailVerificationTokenRepository.delete(verificationToken);

        return "Email Verified Successfully";
    }
}