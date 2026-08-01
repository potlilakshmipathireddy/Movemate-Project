package com.example.demo.cityexplorer.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "city_details")
public class CityDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cityName;
    private String state;
    private String overview;
    private String climateInfo;
    private String idealVisitMonths;
    private String transitOverview;
    private String bannerImageUrl;
    private String Description;

    @ElementCollection
    private List<String> localDelicacies = new ArrayList<>();

    @ElementCollection
    private List<String> emergencyContacts = new ArrayList<>();

    public CityDetail() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getOverview() { return overview; }
    public void setOverview(String overview) { this.overview = overview; }
    public String getClimateInfo() { return climateInfo; }
    public void setClimateInfo(String climateInfo) { this.climateInfo = climateInfo; }
    public String getIdealVisitMonths() { return idealVisitMonths; }
    public void setIdealVisitMonths(String idealVisitMonths) { this.idealVisitMonths = idealVisitMonths; }
    public String getTransitOverview() { return transitOverview; }
    public void setTransitOverview(String transitOverview) { this.transitOverview = transitOverview; }
    public String getBannerImageUrl() { return bannerImageUrl; }
    public void setBannerImageUrl(String bannerImageUrl) { this.bannerImageUrl = bannerImageUrl; }
    public List<String> getLocalDelicacies() { return localDelicacies; }
    public void setLocalDelicacies(List<String> localDelicacies) { this.localDelicacies = localDelicacies; }
    public List<String> getEmergencyContacts() { return emergencyContacts; }
    public void setEmergencyContacts(List<String> emergencyContacts) { this.emergencyContacts = emergencyContacts; }

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	
}