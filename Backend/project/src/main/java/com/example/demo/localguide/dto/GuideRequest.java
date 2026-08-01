package com.example.demo.localguide.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class GuideRequest {

    @NotBlank(message = "Name is required")
    private String name;

    private Integer age;
    private String gender;
    private Boolean verified;

    @NotBlank(message = "City is required")
    private String city;

    private String specialization;
    private Integer experienceYears;
    private Double hourlyRate;
    private String guideType;
    private Boolean isAvailable;
    private java.util.List<String> languages;
    private java.util.List<String> servicesOffered;
    private String about;
    private String profileImageUrl;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public Double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(Double hourlyRate) { this.hourlyRate = hourlyRate; }

    public String getGuideType() { return guideType; }
    public void setGuideType(String guideType) { this.guideType = guideType; }

    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }

    public java.util.List<String> getLanguages() { return languages; }
    public void setLanguages(java.util.List<String> languages) { this.languages = languages; }

    public java.util.List<String> getServicesOffered() { return servicesOffered; }
    public void setServicesOffered(java.util.List<String> servicesOffered) { this.servicesOffered = servicesOffered; }

    public String getAbout() { return about; }
    public void setAbout(String about) { this.about = about; }

    public String getProfileImageUrl() { return profileImageUrl; }
    public void setProfileImageUrl(String profileImageUrl) { this.profileImageUrl = profileImageUrl; }
}