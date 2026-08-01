package com.example.demo.travel.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.travel.enums.AccommodationPreference;
import com.example.demo.travel.enums.BudgetRange;
import com.example.demo.travel.enums.TransportationPreference;
import com.example.demo.travel.enums.TravelCategory;

public class TripResponse {

    private Long id;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer durationDays;
    private Integer numberOfTravelers;
    private Double totalBudget;
    private BudgetRange budgetRange;
    private TravelCategory category;
    private TransportationPreference transportationPreference;
    private AccommodationPreference accommodationPreference;
    private String foodPreference;
    private String userEmail;
    private LocalDateTime createdAt;

    private List<ItineraryDTO> itineraries;
    private ExpenseSummaryDTO expenseSummary;

    public TripResponse() {
    }

    // Inner DTO for Itinerary responses updated for flexible activities
    public static class ItineraryDTO {
        private Long id;
        private Integer dayNumber;
        private String timeSlot;
        private String title;
        private String category;
        private double cost;

        public ItineraryDTO() {}

        public ItineraryDTO(Long id, Integer dayNumber, String timeSlot, String title, String category, double cost) {
            this.id = id;
            this.dayNumber = dayNumber;
            this.timeSlot = timeSlot;
            this.title = title;
            this.category = category;
            this.cost = cost;
        }

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public Integer getDayNumber() { return dayNumber; }
        public void setDayNumber(Integer dayNumber) { this.dayNumber = dayNumber; }
        public String getTimeSlot() { return timeSlot; }
        public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public double getCost() { return cost; }
        public void setCost(double cost) { this.cost = cost; }
    }

    
    public static class ExpenseSummaryDTO {
        private Double accommodationCost;
        private Double foodCost;
        private Double transportCost;
        private Double ticketsCost;
        private Double shoppingCost;
        private Double totalEstimatedCost;

        public ExpenseSummaryDTO() {}

        public ExpenseSummaryDTO(Double accommodationCost, Double foodCost, Double transportCost, 
                                 Double ticketsCost, Double shoppingCost, Double totalEstimatedCost) {
            this.accommodationCost = accommodationCost;
            this.foodCost = foodCost;
            this.transportCost = transportCost;
            this.ticketsCost = ticketsCost;
            this.shoppingCost = shoppingCost;
            this.totalEstimatedCost = totalEstimatedCost;
        }

        public Double getAccommodationCost() { return accommodationCost; }
        public void setAccommodationCost(Double accommodationCost) { this.accommodationCost = accommodationCost; }
        public Double getFoodCost() { return foodCost; }
        public void setFoodCost(Double foodCost) { this.foodCost = foodCost; }
        public Double getTransportCost() { return transportCost; }
        public void setTransportCost(Double transportCost) { this.transportCost = transportCost; }
        public Double getTicketsCost() { return ticketsCost; }
        public void setTicketsCost(Double ticketsCost) { this.ticketsCost = ticketsCost; }
        public Double getShoppingCost() { return shoppingCost; }
        public void setShoppingCost(Double shoppingCost) { this.shoppingCost = shoppingCost; }
        public Double getTotalEstimatedCost() { return totalEstimatedCost; }
        public void setTotalEstimatedCost(Double totalEstimatedCost) { this.totalEstimatedCost = totalEstimatedCost; }
    }

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public Integer getDurationDays() { return durationDays; }
    public void setDurationDays(Integer durationDays) { this.durationDays = durationDays; }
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
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public List<ItineraryDTO> getItineraries() { return itineraries; }
    public void setItineraries(List<ItineraryDTO> itineraries) { this.itineraries = itineraries; }
    public ExpenseSummaryDTO getExpenseSummary() { return expenseSummary; }
    public void setExpenseSummary(ExpenseSummaryDTO expenseSummary) { this.expenseSummary = expenseSummary; }
}