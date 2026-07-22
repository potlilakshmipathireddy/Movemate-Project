package com.example.demo.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ChangePasswordRequest;
import com.example.demo.entity.PasswordResetToken;
import com.example.demo.entity.ResetPasswordRequest;
import com.example.demo.entity.UserInfo;
import com.example.demo.repository.UserInfoRepository;

@Service
public class UserInfoService implements UserDetailsService {

    private final UserInfoRepository repository;
    private final PasswordEncoder encoder;
    private final PasswordResetTokenService passwordResetTokenService;

    @Autowired
    public UserInfoService(UserInfoRepository repository,
                           PasswordEncoder encoder,
                           PasswordResetTokenService passwordResetTokenService) {

        this.repository = repository;
        this.encoder = encoder;
        this.passwordResetTokenService = passwordResetTokenService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<UserInfo> userInfo = repository.findByEmail(username);

        if (userInfo.isEmpty()) {
            throw new UsernameNotFoundException("User not found with email: " + username);
        }

        UserInfo user = userInfo.get();

        return new UserInfoDetails(user);
    }

    public String addUser(UserInfo userInfo) {

        // Encrypt password before saving
        userInfo.setPassword(encoder.encode(userInfo.getPassword()));
        
        userInfo.setEnabled(false);

        repository.save(userInfo);

        return "User added successfully!";
    }
    public UserInfo findByEmail(String email) {

        return repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Change Password (User already logged in)
    public String changePassword(ChangePasswordRequest request) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        UserInfo user = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        if (!encoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Old Password is Incorrect");
        }

        user.setPassword(
                encoder.encode(request.getNewPassword())
        );

        repository.save(user);

        return "Password Changed Successfully";
    }

    // Reset Password (Forgot Password)
    public String resetPassword(ResetPasswordRequest request) {

        PasswordResetToken passwordResetToken =
                passwordResetTokenService.findByToken(request.getToken())
                .orElseThrow(() -> new RuntimeException("Invalid Reset Token"));

        passwordResetTokenService.verifyExpiration(passwordResetToken);

        UserInfo user = passwordResetToken.getUser();

        user.setPassword(
                encoder.encode(request.getNewPassword())
        );

        repository.save(user);

        passwordResetTokenService.deleteByUser(user);

        return "Password Reset Successfully";
    }
}