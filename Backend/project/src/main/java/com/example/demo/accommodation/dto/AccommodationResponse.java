package com.example.demo.accommodation.dto;

import java.time.LocalDateTime;

import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;

public class AccommodationResponse {

    private Long id;

    private String title;

    private String description;

    private String city;

    private String area;

    private String address;

    private Double rent;

    private Gender gender;

    private RoomType roomType;

    private AccommodationType accommodationType;

    private Integer availableBeds;

    private String ownerName;

    private String ownerContactNumber;

    private String imageUrl;

    private String ownerEmail;

    private boolean wifiAvailable;

    private boolean parkingAvailable;

    private boolean foodAvailable;

    private boolean attachedBathroom;

    private LocalDateTime createdAt;

    public AccommodationResponse() {
    }

    public AccommodationResponse(Long id, String title, String description, String city, String area,
            String address, Double rent, Gender gender, RoomType roomType,
            AccommodationType accommodationType, Integer availableBeds,
            String ownerName, String ownerContactNumber,
            String imageUrl, String ownerEmail,
            boolean wifiAvailable, boolean parkingAvailable,
            boolean foodAvailable, boolean attachedBathroom,
            LocalDateTime createdAt) {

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