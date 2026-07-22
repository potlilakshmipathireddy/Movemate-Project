package com.example.demo.services;

import java.time.Instant;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.RefreshToken;
import com.example.demo.entity.UserInfo;
import com.example.demo.repository.RefreshTokenRepository;
import com.example.demo.repository.UserInfoRepository;

@Service
public class RefreshTokenService {

    private final long refreshTokenDuration = 7 * 24 * 60 * 60 * 1000L;

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserInfoRepository userInfoRepository;
    private final JwtService jwtService;

    public RefreshTokenService(
            RefreshTokenRepository refreshTokenRepository,
            UserInfoRepository userInfoRepository,
            JwtService jwtService) {

        this.refreshTokenRepository = refreshTokenRepository;
        this.userInfoRepository = userInfoRepository;
        this.jwtService = jwtService;
    }

    // Create Refresh Token
    public RefreshToken createRefreshToken(String email) {

        UserInfo user = userInfoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Delete old refresh token if exists
        refreshTokenRepository.findByUser(user)
                .ifPresent(refreshTokenRepository::delete);

        RefreshToken refreshToken = new RefreshToken();

        refreshToken.setUser(user);

        // Generate JWT Refresh Token
        refreshToken.setToken(
        		jwtService.generateRefreshToken(user)
        );

        refreshToken.setExpiryDate(
                Instant.now().plusMillis(refreshTokenDuration)
        );

        return refreshTokenRepository.save(refreshToken);
    }

    // Find Refresh Token
    public Optional<RefreshToken> findByToken(String token) {

        return refreshTokenRepository.findByToken(token);
    }

    // Verify Expiration
    public RefreshToken verifyExpiration(RefreshToken token) {

        if (!jwtService.validateRefreshToken(token.getToken())) {

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh Token Expired. Please login again."
            );
        }

        return token;
    }

    // Delete by User
    public void deleteByUser(UserInfo user) {

        refreshTokenRepository.deleteByUser(user);
    }

    // Delete by Token
    public void deleteByToken(String token) {

        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() ->
                        new RuntimeException("Refresh Token not found"));

        refreshTokenRepository.delete(refreshToken);
    }

}