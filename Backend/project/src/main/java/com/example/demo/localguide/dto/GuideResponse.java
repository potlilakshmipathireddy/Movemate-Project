package com.example.demo.localguide.dto;

import java.util.List;

import com.example.demo.localguide.enums.Gender;
import com.example.demo.localguide.enums.GuideType;

public class GuideResponse {

    private Long id;
    private String name;
    private Integer age;
    private Gender gender;
    private Boolean verified;
    private String city;
    private String specialization;
    private Integer experienceYears;
    private Double hourlyRate;
    private Double rating;
    private Integer totalReviews;
    private GuideType guideType;
    private Boolean isAvailable;
    private List<String> languages;
    private List<String> servicesOffered;
    private String about;
    private String profileImageUrl;

    public GuideResponse() {
    }

	public GuideResponse(Long id, String name, Integer age, Gender gender, Boolean verified, String city,
			String specialization, Integer experienceYears, Double hourlyRate, Double rating, Integer totalReviews,
			GuideType guideType, Boolean isAvailable, List<String> languages, List<String> servicesOffered,
			String about, String profileImageUrl) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.verified = verified;
		this.city = city;
		this.specialization = specialization;
		this.experienceYears = experienceYears;
		this.hourlyRate = hourlyRate;
		this.rating = rating;
		this.totalReviews = totalReviews;
		this.guideType = guideType;
		this.isAvailable = isAvailable;
		this.languages = languages;
		this.servicesOffered = servicesOffered;
		this.about = about;
		this.profileImageUrl = profileImageUrl;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public Boolean getVerified() {
		return verified;
	}

	public void setVerified(Boolean verified) {
		this.verified = verified;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public Integer getExperienceYears() {
		return experienceYears;
	}

	public void setExperienceYears(Integer experienceYears) {
		this.experienceYears = experienceYears;
	}

	public Double getHourlyRate() {
		return hourlyRate;
	}

	public void setHourlyRate(Double hourlyRate) {
		this.hourlyRate = hourlyRate;
	}

	public Double getRating() {
		return rating;
	}

	public void setRating(Double rating) {
		this.rating = rating;
	}

	public Integer getTotalReviews() {
		return totalReviews;
	}

	public void setTotalReviews(Integer totalReviews) {
		this.totalReviews = totalReviews;
	}

	public GuideType getGuideType() {
		return guideType;
	}

	public void setGuideType(GuideType guideType) {
		this.guideType = guideType;
	}

	public Boolean getIsAvailable() {
		return isAvailable;
	}

	public void setIsAvailable(Boolean isAvailable) {
		this.isAvailable = isAvailable;
	}

	public List<String> getLanguages() {
		return languages;
	}

	public void setLanguages(List<String> languages) {
		this.languages = languages;
	}

	public List<String> getServicesOffered() {
		return servicesOffered;
	}

	public void setServicesOffered(List<String> servicesOffered) {
		this.servicesOffered = servicesOffered;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public String getProfileImageUrl() {
		return profileImageUrl;
	}

	public void setProfileImageUrl(String profileImageUrl) {
		this.profileImageUrl = profileImageUrl;
	}

   
}