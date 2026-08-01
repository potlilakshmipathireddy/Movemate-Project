package com.example.demo.settings.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.example.demo.settings.enums.Theme;
import com.example.demo.settings.enums.Language;

@Entity
@Table(name = "user_settings")
public class UserSettings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false, unique = true)
    private Long userId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Theme theme = Theme.LIGHT; // Enum type instead of String

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Language language = Language.ENGLISH; // Enum type instead of String

    @Column(nullable = false)
    private Boolean emailNotifications = true;

    @Column(nullable = false)
    private Boolean pushNotifications = true;

    @Column(nullable = false)
    private Boolean profileVisibility = true;

    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    // Default Constructor
    public UserSettings() {}

    // Constructor with User ID
    public UserSettings(Long userId) {
        this.userId = userId;
    }
    

    public UserSettings(Long id, Long userId, Theme theme, Language language, Boolean emailNotifications,
			Boolean pushNotifications, Boolean profileVisibility, LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.userId = userId;
		this.theme = theme;
		this.language = language;
		this.emailNotifications = emailNotifications;
		this.pushNotifications = pushNotifications;
		this.profileVisibility = profileVisibility;
		this.updatedAt = updatedAt;
	}

	// Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Theme getTheme() { return theme; }
    public void setTheme(Theme theme) { this.theme = theme; }

    public Language getLanguage() { return language; }
    public void setLanguage(Language language) { this.language = language; }

    public Boolean getEmailNotifications() { return emailNotifications; }
    public void setEmailNotifications(Boolean emailNotifications) { this.emailNotifications = emailNotifications; }

    public Boolean getPushNotifications() { return pushNotifications; }
    public void setPushNotifications(Boolean pushNotifications) { this.pushNotifications = pushNotifications; }

    public Boolean getProfileVisibility() { return profileVisibility; }
    public void setProfileVisibility(Boolean profileVisibility) { this.profileVisibility = profileVisibility; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}