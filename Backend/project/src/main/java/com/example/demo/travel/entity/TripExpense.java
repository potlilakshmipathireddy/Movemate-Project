package com.example.demo.travel.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "trip_expenses")
public class TripExpense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Double accommodationCost;

    @Column(nullable = false)
    private Double foodCost;

    @Column(nullable = false)
    private Double transportCost;

    @Column(nullable = false)
    private Double ticketsCost;

    @Column(nullable = false)
    private Double shoppingCost;

    @Column(nullable = false)
    private Double totalEstimatedCost;

    @OneToOne
    @JoinColumn(name = "trip_id", nullable = false)
    @JsonBackReference
    private Trip trip;

    public TripExpense() {
    }

    public TripExpense(Double accommodationCost, Double foodCost, Double transportCost, 
                       Double ticketsCost, Double shoppingCost, Double totalEstimatedCost) {
        this.accommodationCost = accommodationCost;
        this.foodCost = foodCost;
        this.transportCost = transportCost;
        this.ticketsCost = ticketsCost;
        this.shoppingCost = shoppingCost;
        this.totalEstimatedCost = totalEstimatedCost;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public Trip getTrip() { return trip; }
    public void setTrip(Trip trip) { this.trip = trip; }
}