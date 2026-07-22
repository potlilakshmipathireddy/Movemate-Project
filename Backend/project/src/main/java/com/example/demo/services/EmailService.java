package com.example.demo.services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    // Password Reset Mail
    public void sendPasswordResetEmail(String toEmail, String token) {

        String subject = "Password Reset Request";

        String resetLink =
                "http://localhost:5173/reset-password?token=" + token;

        String body =
                "Hello,\n\n"
                + "You requested to reset your password.\n\n"
                + "Click the link below:\n"
                + resetLink
                + "\n\nThis link is valid for 15 minutes."
                + "\n\nThank You.";

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("sahaplpr@gmail.com");
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }

    // Email Verification Mail
    public void sendVerificationEmail(String toEmail, String token) {

        String subject = "Verify Your Email";

        String verificationLink =
        		"http://localhost:5173/verify?token=" + token;

        String body =
                "Hello,\n\n"
                + "Welcome to Sahara.\n\n"
                + "Please verify your email by clicking the link below:\n\n"
                + verificationLink
                + "\n\nThis link is valid for 24 hours."
                + "\n\nThank You.";

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom("sahaplpr@gmail.com");
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}