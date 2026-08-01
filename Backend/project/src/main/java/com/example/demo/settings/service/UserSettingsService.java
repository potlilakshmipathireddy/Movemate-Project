package com.example.demo.settings.service;

import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

import com.example.demo.settings.dto.PasswordChangeDTO;
import com.example.demo.settings.dto.UserSettingsDTO;
import com.example.demo.settings.entity.UserSettings;
import com.example.demo.settings.repository.UserSettingsRepository;

@Service
public class UserSettingsService {

    private final UserSettingsRepository settingsRepository;

    public UserSettingsService(UserSettingsRepository settingsRepository) {
        this.settingsRepository = settingsRepository;
    }

    // Fetch user settings or initialize default settings if none exist
    public UserSettings getSettingsByUserId(Long userId) {
        return settingsRepository.findByUserId(userId)
                .orElseGet(() -> settingsRepository.save(new UserSettings(userId)));
    }

    // Update settings using Enum values
    public UserSettings updateSettings(Long userId, UserSettingsDTO dto) {
        UserSettings settings = getSettingsByUserId(userId);

        if (dto.getTheme() != null) {
            settings.setTheme(dto.getTheme());
        }
        if (dto.getLanguage() != null) {
            settings.setLanguage(dto.getLanguage());
        }
        if (dto.getEmailNotifications() != null) {
            settings.setEmailNotifications(dto.getEmailNotifications());
        }
        if (dto.getPushNotifications() != null) {
            settings.setPushNotifications(dto.getPushNotifications());
        }
        if (dto.getProfileVisibility() != null) {
            settings.setProfileVisibility(dto.getProfileVisibility());
        }

        settings.setUpdatedAt(LocalDateTime.now());
        return settingsRepository.save(settings);
    }

    // Update security/password
    public String changePassword(Long userId, PasswordChangeDTO dto) {
        if (dto.getNewPassword() == null || dto.getNewPassword().length() < 6) {
            throw new IllegalArgumentException("New password must be at least 6 characters long.");
        }
        // PasswordEncoder / User update logic goes here
        return "Password changed successfully!";
    }
}