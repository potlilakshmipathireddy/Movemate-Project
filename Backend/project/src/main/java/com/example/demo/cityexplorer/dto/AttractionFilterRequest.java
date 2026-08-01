package com.example.demo.cityexplorer.dto;

import com.example.demo.cityexplorer.enums.AttractionCategory;
import com.example.demo.cityexplorer.enums.ExpenseTier;

public class AttractionFilterRequest {

    private String city;
    private AttractionCategory category;
    private ExpenseTier expenseTier;
    private Double minRating;
    private Boolean verifiedOnly;

    public AttractionFilterRequest() {
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public AttractionCategory getCategory() { return category; }
    public void setCategory(AttractionCategory category) { this.category = category; }

    public ExpenseTier getExpenseTier() { return expenseTier; }
    public void setExpenseTier(ExpenseTier expenseTier) { this.expenseTier = expenseTier; }

    public Double getMinRating() { return minRating; }
    public void setMinRating(Double minRating) { this.minRating = minRating; }

    public Boolean getVerifiedOnly() { return verifiedOnly; }
    public void setVerifiedOnly(Boolean verifiedOnly) { this.verifiedOnly = verifiedOnly; }
}