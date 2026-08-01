package com.example.demo.travel.dto;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.travel.enums.AccommodationPreference;
import com.example.demo.travel.enums.BudgetRange;
import com.example.demo.travel.enums.TransportationPreference;
import com.example.demo.travel.enums.TravelCategory;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TripRequest {

    @NotBlank(message = "Destination is required")
    private String destination;

    @NotNull(message = "Start date is required")
    @FutureOrPresent(message = "Start date cannot be in the past")
    private LocalDate startDate;

    @NotNull(message = "End date is required")
    private LocalDate endDate;

    @NotNull(message = "Number of travelers is required")
    @Min(value = 1, message = "At least one traveler is required")
    private Integer numberOfTravelers;

    @NotNull(message = "Budget amount is required")
    @Positive(message = "Budget must be greater than zero")
    private Double totalBudget;

    private BudgetRange budgetRange;

    @NotNull(message = "Category is required")
    private TravelCategory category;

    @NotNull(message = "Transportation preference is required")
    private TransportationPreference transportationPreference;

    @NotNull(message = "Accommodation preference is required")
    private AccommodationPreference accommodationPreference;

    private String foodPreference;
    private List<String> interests;

    public TripRequest() {
    }

    // Getters and Setters
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Integer getNumberOfTravelers() { return numberOfTravelers; }
    public void setNumberOfTravelers(Integer numberOfTravelers) { this.numberOfTravelers = numberOfTravelers; }
    public Double getTotalBudget() { return totalBudget; }
    public void setTotalBudget(Double totalBudget) { this.totalBudget = totalBudget; }
    public BudgetRange getBudgetRange() { return budgetRange; }
    public void setBudgetRange(BudgetRange budgetRange) { this.budgetRange = budgetRange; }
    public TravelCategory getCategory() { return category; }
    public void setCategory(TravelCategory category) { this.category = category; }
    public TransportationPreference getTransportationPreference() { return transportationPreference; }
    public void setTransportationPreference(TransportationPreference transportationPreference) { this.transportationPreference = transportationPreference; }
    public AccommodationPreference getAccommodationPreference() { return accommodationPreference; }
    public void setAccommodationPreference(AccommodationPreference accommodationPreference) { this.accommodationPreference = accommodationPreference; }
    public String getFoodPreference() { return foodPreference; }
    public void setFoodPreference(String foodPreference) { this.foodPreference = foodPreference; }
    public List<String> getInterests() { return interests; }
    public void setInterests(List<String> interests) { this.interests = interests; }
}