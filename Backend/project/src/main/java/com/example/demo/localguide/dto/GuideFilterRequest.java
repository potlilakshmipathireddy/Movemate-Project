package com.example.demo.localguide.dto;

import java.util.List;

import com.example.demo.localguide.enums.Gender;
import com.example.demo.localguide.enums.GuideType;

public class GuideFilterRequest {

    private String city;
    private Integer minExperience;
    private List<String> languages;
    private Gender gender;
    private GuideType guideType;
    private Double maxHourlyRate;
    private Double minRating;

    public GuideFilterRequest() {
    }

	public GuideFilterRequest(String city, Integer minExperience, List<String> languages, Gender gender,
			GuideType guideType, Double maxHourlyRate, Double minRating) {
		super();
		this.city = city;
		this.minExperience = minExperience;
		this.languages = languages;
		this.gender = gender;
		this.guideType = guideType;
		this.maxHourlyRate = maxHourlyRate;
		this.minRating = minRating;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Integer getMinExperience() {
		return minExperience;
	}

	public void setMinExperience(Integer minExperience) {
		this.minExperience = minExperience;
	}

	public List<String> getLanguages() {
		return languages;
	}

	public void setLanguages(List<String> languages) {
		this.languages = languages;
	}

	public Gender getGender() {
		return gender;
	}

	public void setGender(Gender gender) {
		this.gender = gender;
	}

	public GuideType getGuideType() {
		return guideType;
	}

	public void setGuideType(GuideType guideType) {
		this.guideType = guideType;
	}

	public Double getMaxHourlyRate() {
		return maxHourlyRate;
	}

	public void setMaxHourlyRate(Double maxHourlyRate) {
		this.maxHourlyRate = maxHourlyRate;
	}

	public Double getMinRating() {
		return minRating;
	}

	public void setMinRating(Double minRating) {
		this.minRating = minRating;
	}
    
}