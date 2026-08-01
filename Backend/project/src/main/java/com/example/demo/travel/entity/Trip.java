package com.example.demo.travel.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.example.demo.travel.enums.AccommodationPreference;
import com.example.demo.travel.enums.BudgetRange;
import com.example.demo.travel.enums.TransportationPreference;
import com.example.demo.travel.enums.TravelCategory;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "trips")
public class Trip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String destination;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    @Column(nullable = false)
    private Integer numberOfTravelers;

    @Column(nullable = false)
    private Double totalBudget;

    @Enumerated(EnumType.STRING)
    private BudgetRange budgetRange;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TravelCategory category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransportationPreference transportationPreference;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccommodationPreference accommodationPreference;

    private String foodPreference;

    @Column(nullable = false)
    private String userEmail;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private List<TripItinerary> itineraries = new ArrayList<>();

    @OneToOne(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private TripExpense expenseSummary;

    public Trip() {
    }

    public Trip(Long id, String destination, LocalDate startDate, LocalDate endDate, Integer numberOfTravelers,
            Double totalBudget, BudgetRange budgetRange, TravelCategory category,
            TransportationPreference transportationPreference, AccommodationPreference accommodationPreference,
            String foodPreference, String userEmail, LocalDateTime createdAt, List<TripItinerary> itineraries,
            TripExpense expenseSummary) {
        super();
        this.id = id;
        this.destination = destination;
        this.startDate = startDate;
        this.endDate = endDate;
        this.numberOfTravelers = numberOfTravelers;
        this.totalBudget = totalBudget;
        this.budgetRange = budgetRange;
        this.category = category;
        this.transportationPreference = transportationPreference;
        this.accommodationPreference = accommodationPreference;
        this.foodPreference = foodPreference;
        this.userEmail = userEmail;
        this.createdAt = createdAt;
        this.itineraries = itineraries;
        this.expenseSummary = expenseSummary;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // --- Helper Methods ---

    public void addItinerary(TripItinerary itinerary) {
        itineraries.add(itinerary);
        itinerary.setTrip(this);
    }

    public void setExpenseSummary(TripExpense expenseSummary) {
        this.expenseSummary = expenseSummary;
        if (expenseSummary != null) {
            expenseSummary.setTrip(this);
        }
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Integer getNumberOfTravelers() {
        return numberOfTravelers;
    }

    public void setNumberOfTravelers(Integer numberOfTravelers) {
        this.numberOfTravelers = numberOfTravelers;
    }

    public Double getTotalBudget() {
        return totalBudget;
    }

    public void setTotalBudget(Double totalBudget) {
        this.totalBudget = totalBudget;
    }

    public BudgetRange getBudgetRange() {
        return budgetRange;
    }

    public void setBudgetRange(BudgetRange budgetRange) {
        this.budgetRange = budgetRange;
    }

    public TravelCategory getCategory() {
        return category;
    }

    public void setCategory(TravelCategory category) {
        this.category = category;
    }

    public TransportationPreference getTransportationPreference() {
        return transportationPreference;
    }

    public void setTransportationPreference(TransportationPreference transportationPreference) {
        this.transportationPreference = transportationPreference;
    }

    public AccommodationPreference getAccommodationPreference() {
        return accommodationPreference;
    }

    public void setAccommodationPreference(AccommodationPreference accommodationPreference) {
        this.accommodationPreference = accommodationPreference;
    }

    public String getFoodPreference() {
        return foodPreference;
    }

    public void setFoodPreference(String foodPreference) {
        this.foodPreference = foodPreference;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<TripItinerary> getItineraries() {
        return itineraries;
    }

    public void setItineraries(List<TripItinerary> itineraries) {
        this.itineraries = itineraries;
    }

    public TripExpense getExpenseSummary() {
        return expenseSummary;
    }
}