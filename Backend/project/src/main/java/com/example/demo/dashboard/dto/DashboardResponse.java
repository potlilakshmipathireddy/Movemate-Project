package com.example.demo.dashboard.dto;

import java.util.List;

public class DashboardResponse {
    private String name;
    private List<QuickAction> quickActions;
    private Long totalAccommodations;
    private Long totalRoommates;
    private Long totalTrips;
    private Long savedPlaces;
    private List<?> recentAccommodations;
    private List<?> recentRoommates;

    // Constructor matching the service return object
    public DashboardResponse(String name, List<QuickAction> quickActions, Long totalAccommodations, 
                             Long totalRoommates, Long totalTrips, Long savedPlaces, 
                             List<?> recentAccommodations, List<?> recentRoommates) {
        this.name = name;
        this.quickActions = quickActions;
        this.totalAccommodations = totalAccommodations;
        this.totalRoommates = totalRoommates;
        this.totalTrips = totalTrips;
        this.savedPlaces = savedPlaces;
        this.recentAccommodations = recentAccommodations;
        this.recentRoommates = recentRoommates;
    }

    // Getters
    public String getName() { return name; }
    public List<QuickAction> getQuickActions() { return quickActions; }
    public Long getTotalAccommodations() { return totalAccommodations; }
    public Long getTotalRoommates() { return totalRoommates; }
    public Long getTotalTrips() { return totalTrips; }
    public Long getSavedPlaces() { return savedPlaces; }
    public List<?> getRecentAccommodations() { return recentAccommodations; }
    public List<?> getRecentRoommates() { return recentRoommates; }
}