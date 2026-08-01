package com.example.demo.cityexplorer.dto;

import java.util.List;

import com.example.demo.cityexplorer.enums.AttractionCategory;
import com.example.demo.cityexplorer.enums.ExpenseTier;

public class AttractionResponse {

    private Long id;
    private String name;
    private String city;
    private String area;
    private AttractionCategory category;
    private String description;
    private String bestTimeToVisit;
    private Double entryFee;
    private ExpenseTier expenseTier;
    private Double rating;
    private Integer totalReviews;
    private String openingHours;
    private String address;
    private Double latitude;
    private Double longitude;
    private String mainImageUrl;
    private List<String> galleryImages;
    private List<String> highlights;
    private Boolean verified;

    public AttractionResponse() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public AttractionCategory getCategory() { return category; }
    public void setCategory(AttractionCategory category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getBestTimeToVisit() { return bestTimeToVisit; }
    public void setBestTimeToVisit(String bestTimeToVisit) { this.bestTimeToVisit = bestTimeToVisit; }
    public Double getEntryFee() { return entryFee; }
    public void setEntryFee(Double entryFee) { this.entryFee = entryFee; }
    public ExpenseTier getExpenseTier() { return expenseTier; }
    public void setExpenseTier(ExpenseTier expenseTier) { this.expenseTier = expenseTier; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public Integer getTotalReviews() { return totalReviews; }
    public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
    public String getOpeningHours() { return openingHours; }
    public void setOpeningHours(String openingHours) { this.openingHours = openingHours; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public String getMainImageUrl() { return mainImageUrl; }
    public void setMainImageUrl(String mainImageUrl) { this.mainImageUrl = mainImageUrl; }
    public List<String> getGalleryImages() { return galleryImages; }
    public void setGalleryImages(List<String> galleryImages) { this.galleryImages = galleryImages; }
    public List<String> getHighlights() { return highlights; }
    public void setHighlights(List<String> highlights) { this.highlights = highlights; }
    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }
}