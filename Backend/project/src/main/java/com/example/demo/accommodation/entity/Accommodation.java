package com.example.demo.accommodation.entity;

import java.time.LocalDateTime;

import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "accommodation")
public class Accommodation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 1000)
    private String description;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String area;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private Double rent;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "room_type", nullable = false, length = 50)
    private RoomType roomType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccommodationType accommodationType;

    @Column(nullable = false)
    private Integer availableBeds;

    @Column(nullable = false)
    private String ownerName;

    @Column(nullable = false)
    private String ownerContactNumber;

    @Column(length = 500)
    private String imageUrl;

    @Column(nullable = false)
    private String ownerEmail;

    @Column(nullable = false)
    private boolean wifiAvailable;

    @Column(nullable = false)
    private boolean parkingAvailable;

    @Column(nullable = false)
    private boolean foodAvailable;

    @Column(nullable = false)
    private boolean attachedBathroom;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Accommodation() {
    }

    public Accommodation(Long id, String title, String description, String city, String area, String address,
            Double rent, Gender gender, RoomType roomType, AccommodationType accommodationType,
            Integer availableBeds, String ownerName, String ownerContactNumber, String imageUrl,
            String ownerEmail, boolean wifiAvailable, boolean parkingAvailable,
            boolean foodAvailable, boolean attachedBathroom, LocalDateTime createdAt) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.city = city;
        this.area = area;
        this.address = address;
        this.rent = rent;
        this.gender = gender;
        this.roomType = roomType;
        this.accommodationType = accommodationType;
        this.availableBeds = availableBeds;
        this.ownerName = ownerName;
        this.ownerContactNumber = ownerContactNumber;
        this.imageUrl = imageUrl;
        this.ownerEmail = ownerEmail;
        this.wifiAvailable = wifiAvailable;
        this.parkingAvailable = parkingAvailable;
        this.foodAvailable = foodAvailable;
        this.attachedBathroom = attachedBathroom;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Double getRent() {
        return rent;
    }

    public void setRent(Double rent) {
        this.rent = rent;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    public AccommodationType getAccommodationType() {
        return accommodationType;
    }

    public void setAccommodationType(AccommodationType accommodationType) {
        this.accommodationType = accommodationType;
    }

    public Integer getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(Integer availableBeds) {
        this.availableBeds = availableBeds;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerContactNumber() {
        return ownerContactNumber;
    }

    public void setOwnerContactNumber(String ownerContactNumber) {
        this.ownerContactNumber = ownerContactNumber;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public boolean isWifiAvailable() {
        return wifiAvailable;
    }

    public void setWifiAvailable(boolean wifiAvailable) {
        this.wifiAvailable = wifiAvailable;
    }

    public boolean isParkingAvailable() {
        return parkingAvailable;
    }

    public void setParkingAvailable(boolean parkingAvailable) {
        this.parkingAvailable = parkingAvailable;
    }

    public boolean isFoodAvailable() {
        return foodAvailable;
    }

    public void setFoodAvailable(boolean foodAvailable) {
        this.foodAvailable = foodAvailable;
    }

    public boolean isAttachedBathroom() {
        return attachedBathroom;
    }

    public void setAttachedBathroom(boolean attachedBathroom) {
        this.attachedBathroom = attachedBathroom;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}