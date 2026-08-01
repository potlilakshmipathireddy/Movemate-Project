package com.example.demo.accommodation.dto;

import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class AccommodationRequest {

	@NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Area is required")
    private String area;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Rent is required")
    @Positive(message = "Rent must be greater than zero")
    private Double rent;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Room Type is required")
    private RoomType roomType;

    @NotNull(message = "Accommodation Type is required")
    private AccommodationType accommodationType;

    @NotNull(message = "Available Beds is required")
    @Min(value = 1, message = "Available beds must be at least 1")
    private Integer availableBeds;

    @NotBlank(message = "Owner Name is required")
    private String ownerName;

    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Invalid Mobile Number"
    )
    private String ownerContactNumber;

    private String imageUrl;

    private boolean wifiAvailable;

    private boolean parkingAvailable;

    private boolean foodAvailable;

    private boolean attachedBathroom;

    public AccommodationRequest() {
    }

    public AccommodationRequest(String title, String description, String city, String area, String address,
            Double rent, Gender gender, RoomType roomType, AccommodationType accommodationType,
            Integer availableBeds, String ownerName, String ownerContactNumber, String imageUrl,
            boolean wifiAvailable, boolean parkingAvailable,
            boolean foodAvailable, boolean attachedBathroom) {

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
        this.wifiAvailable = wifiAvailable;
        this.parkingAvailable = parkingAvailable;
        this.foodAvailable = foodAvailable;
        this.attachedBathroom = attachedBathroom;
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

}