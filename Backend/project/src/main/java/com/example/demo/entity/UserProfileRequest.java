package com.example.demo.entity;

public class UserProfileRequest {

    private String fullName;
    private Integer age;
    private String gender;

    private String currentCity;
    private String preferredCity;

    private String foodPreference;
    private String preferredLanguage;

    private String budgetRange;
    private String purposeOfStay;

    public UserProfileRequest() {
    }

    public UserProfileRequest(String fullName, Integer age, String gender,
                              String currentCity, String preferredCity,
                              String foodPreference, String preferredLanguage,
                              String budgetRange, String purposeOfStay) {
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
        this.currentCity = currentCity;
        this.preferredCity = preferredCity;
        this.foodPreference = foodPreference;
        this.preferredLanguage = preferredLanguage;
        this.budgetRange = budgetRange;
        this.purposeOfStay = purposeOfStay;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCurrentCity() {
        return currentCity;
    }

    public void setCurrentCity(String currentCity) {
        this.currentCity = currentCity;
    }

    public String getPreferredCity() {
        return preferredCity;
    }

    public void setPreferredCity(String preferredCity) {
        this.preferredCity = preferredCity;
    }

    public String getFoodPreference() {
        return foodPreference;
    }

    public void setFoodPreference(String foodPreference) {
        this.foodPreference = foodPreference;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public String getBudgetRange() {
        return budgetRange;
    }

    public void setBudgetRange(String budgetRange) {
        this.budgetRange = budgetRange;
    }

    public String getPurposeOfStay() {
        return purposeOfStay;
    }

    public void setPurposeOfStay(String purposeOfStay) {
        this.purposeOfStay = purposeOfStay;
    }
}