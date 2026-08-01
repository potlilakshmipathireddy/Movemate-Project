package com.example.demo.settings.dto;

import com.example.demo.settings.enums.Theme;
import com.example.demo.settings.enums.Language;

public class UserSettingsDTO {

    private Theme theme;
    private Language language;
    private Boolean emailNotifications;
    private Boolean pushNotifications;
    private Boolean profileVisibility;

    public UserSettingsDTO() {}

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
}