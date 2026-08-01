package com.example.demo.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.AuthRequest;
import com.example.demo.entity.BasicInfo;
import com.example.demo.entity.ChangePasswordRequest;
import com.example.demo.entity.EmailVerificationToken;
import com.example.demo.entity.ForgotPasswordRequest;
import com.example.demo.entity.JwtResponse;
import com.example.demo.entity.PasswordResetToken;
import com.example.demo.entity.RefreshToken;
import com.example.demo.entity.RefreshTokenRequest;
import com.example.demo.entity.ResetPasswordRequest;
import com.example.demo.entity.UpdateProfileRequest;
import com.example.demo.entity.UserInfo;
import com.example.demo.entity.UserProfile;
import com.example.demo.entity.UserProfileRequest;
import com.example.demo.services.EmailService;
import com.example.demo.services.EmailVerificationService;
import com.example.demo.services.JwtService;
import com.example.demo.services.PasswordResetTokenService;
import com.example.demo.services.RefreshTokenService;
import com.example.demo.services.UserInfoService;
import com.example.demo.services.UserProfileService;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserInfoService service;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final RefreshTokenService refreshTokenService;
    private final PasswordResetTokenService passwordResetTokenService;
    private final EmailService emailService;
    private final UserProfileService userProfileService;
    private final EmailVerificationService emailVerificationService;

    public UserController(
            UserInfoService service,
            JwtService jwtService,
            AuthenticationManager authenticationManager,
            RefreshTokenService refreshTokenService,
            PasswordResetTokenService passwordResetTokenService,
            EmailService emailService,
            UserProfileService userProfileService,
            EmailVerificationService emailVerificationService) {

        this.service = service;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.refreshTokenService = refreshTokenService;
        this.passwordResetTokenService = passwordResetTokenService;
        this.emailService = emailService;
        this.userProfileService = userProfileService;
        this.emailVerificationService = emailVerificationService;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }

    @PostMapping("/addNewUser")
    public String addNewUser(@RequestBody UserInfo userInfo) {

        service.addUser(userInfo);

        EmailVerificationToken token =
                emailVerificationService.createVerificationToken(userInfo.getEmail());

        emailService.sendVerificationEmail(
                userInfo.getEmail(),
                token.getToken()
        );

        return "Registration Successful. Please verify your email.";
    }
    
    @GetMapping("/verify")
    public ResponseEntity<String> verifyEmail(@RequestParam("token") String token) {

        emailVerificationService.verifyToken(token);

        return ResponseEntity.ok("Email Verified Successfully");
    }

    @PostMapping("/generateToken")
    public JwtResponse authenticateAndGetToken(@RequestBody AuthRequest authRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        authRequest.getUsername(),
                        authRequest.getPassword()));

        if (authentication.isAuthenticated()) {

            UserInfo user = service.findByEmail(authRequest.getUsername());

            String accessToken = jwtService.generateToken(user);
            RefreshToken refreshToken =
                    refreshTokenService.createRefreshToken(authRequest.getUsername());

            return new JwtResponse(
                    accessToken,
                    refreshToken.getToken()
            );
        }

        throw new UsernameNotFoundException("Invalid user request!");
    }

    @PostMapping("/refreshToken")
    public JwtResponse refreshToken(@RequestBody RefreshTokenRequest request) {

        Optional<RefreshToken> refreshToken =
                refreshTokenService.findByToken(request.getRefreshToken());

        if (refreshToken.isEmpty()) {
            throw new RuntimeException("Refresh Token not found");
        }

        RefreshToken token =
                refreshTokenService.verifyExpiration(refreshToken.get());

        UserInfo user = token.getUser();

        String accessToken =
                jwtService.generateToken(user);

        return new JwtResponse(
                accessToken,
                token.getToken()
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestBody RefreshTokenRequest request) {

        refreshTokenService.deleteByToken(request.getRefreshToken());

        SecurityContextHolder.clearContext();

        return ResponseEntity.ok("Logout Successful");
    }

    @PutMapping("/changePassword")
    public String changePassword(@RequestBody ChangePasswordRequest request) {

        return service.changePassword(request);
    }

    @PostMapping("/forgotPassword")
    public String forgotPassword(@RequestBody ForgotPasswordRequest request) {

        PasswordResetToken token =
                passwordResetTokenService.createPasswordResetToken(request.getEmail());

        emailService.sendPasswordResetEmail(
                request.getEmail(),
                token.getToken()
        );

        return "Password Reset Link Sent Successfully";
    }

    @PutMapping("/resetPassword")
    public String resetPassword(@RequestBody ResetPasswordRequest request) {

        return service.resetPassword(request);
    }

    @PostMapping("/user/createProfile")
    public String createProfile(@RequestBody UserProfileRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userProfileService.createProfile(request, email);
    }

    @GetMapping("/user/getProfile")
    public ResponseEntity<UserProfile> getProfile() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        UserProfile profile = userProfileService.getProfile(email);

        if (profile == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(profile);
    }

    @PutMapping("/user/updateProfile")
    public String updateProfile(@RequestBody UpdateProfileRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return userProfileService.updateProfile(request, email);
    }

    @GetMapping("/user/basicinfo")
    public BasicInfo getInfo() {
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        UserInfo user = service.findByEmail(email);
        
        // Updated to pass user.getRoles() dynamically
        return new BasicInfo(user.getName(), user.getEmail(), user.getMobileNumber(), user.getRoles());
    }

    @GetMapping("/user/userProfile")
    public String userProfile() {
        return "Welcome to User Dashboard!";
    }
}