package com.example.demo.savedplaces.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "saved_places")
public class SavedPlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false)
    private String placeName;

    private String city;
    private String category; // e.g., "ATTRACTION", "GUIDE", "HOTEL", "RESTAURANT"
    private Long targetId;   // ID of the guide or attraction
    private String imageUrl;

    private LocalDateTime savedAt;

    public SavedPlace() {}

    @PrePersist
    protected void onCreate() {
        this.savedAt = LocalDateTime.now();
    }

	public SavedPlace(Long id, String userEmail, String placeName, String city, String category, Long targetId,
			String imageUrl, LocalDateTime savedAt) {
		super();
		this.id = id;
		this.userEmail = userEmail;
		this.placeName = placeName;
		this.city = city;
		this.category = category;
		this.targetId = targetId;
		this.imageUrl = imageUrl;
		this.savedAt = savedAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUserEmail() {
		return userEmail;
	}

	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}

	public String getPlaceName() {
		return placeName;
	}

	public void setPlaceName(String placeName) {
		this.placeName = placeName;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Long getTargetId() {
		return targetId;
	}

	public void setTargetId(Long targetId) {
		this.targetId = targetId;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public LocalDateTime getSavedAt() {
		return savedAt;
	}

	public void setSavedAt(LocalDateTime savedAt) {
		this.savedAt = savedAt;
	}
    

    
   
}