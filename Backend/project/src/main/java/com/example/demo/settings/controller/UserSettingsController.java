package com.example.demo.settings.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.settings.dto.PasswordChangeDTO;
import com.example.demo.settings.dto.UserSettingsDTO;
import com.example.demo.settings.entity.UserSettings;
import com.example.demo.settings.service.UserSettingsService;

@RestController
@RequestMapping("/api/settings")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class UserSettingsController {

    private final UserSettingsService settingsService;

    public UserSettingsController(UserSettingsService settingsService) {
        this.settingsService = settingsService;
    }

    // GET /api/settings/{userId}
    @GetMapping("/{userId}")
    public ResponseEntity<UserSettings> getSettings(@PathVariable Long userId) {
        return ResponseEntity.ok(settingsService.getSettingsByUserId(userId));
    }

    // PUT /api/settings/{userId}
    @PutMapping("/{userId}")
    public ResponseEntity<UserSettings> updateSettings(
            @PathVariable Long userId, 
            @RequestBody UserSettingsDTO dto) {
        return ResponseEntity.ok(settingsService.updateSettings(userId, dto));
    }

    // PUT /api/settings/{userId}/password
    @PutMapping("/{userId}/password")
    public ResponseEntity<String> changePassword(
            @PathVariable Long userId, 
            @RequestBody PasswordChangeDTO dto) {
        return ResponseEntity.ok(settingsService.changePassword(userId, dto));
    }
}