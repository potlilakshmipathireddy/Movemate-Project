package com.example.demo.localguide.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.localguide.enums.Gender;
import com.example.demo.localguide.enums.GuideType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "guides")
public class Guide {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Boolean verified = true;
    private String city;
    private String specialization;
    private Integer experienceYears;
    private Double hourlyRate;
    private Double rating = 0.0;
    private Integer totalReviews = 0;

    @Enumerated(EnumType.STRING)
    private GuideType guideType;

    private Boolean isAvailable = true;

    @ElementCollection
    private List<String> languages = new ArrayList<>();

    @ElementCollection
    private List<String> servicesOffered = new ArrayList<>();

    private String about;
    private String profileImageUrl;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "guide", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GuideBooking> bookings = new ArrayList<>();

    @OneToMany(mappedBy = "guide", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<GuideReview> reviews = new ArrayList<>();

    public Guide() {
    }

	public Guide(Long id, String name, Integer age, Gender gender, Boolean verified, String city, String specialization,
			Integer experienceYears, Double hourlyRate, Double rating, Integer totalReviews, GuideType guideType,
			Boolean isAvailable, List<String> languages, List<String> servicesOffered, String about,
			String profileImageUrl, LocalDateTime createdAt, List<GuideBooking> bookings, List<GuideReview> reviews) {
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
		this.createdAt = createdAt;
		this.bookings = bookings;
		this.reviews = reviews;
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

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public List<GuideBooking> getBookings() {
		return bookings;
	}

	public void setBookings(List<GuideBooking> bookings) {
		this.bookings = bookings;
	}

	public List<GuideReview> getReviews() {
		return reviews;
	}

	public void setReviews(List<GuideReview> reviews) {
		this.reviews = reviews;
	}
	
    
}
