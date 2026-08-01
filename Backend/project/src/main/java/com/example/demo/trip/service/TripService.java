package com.example.demo.trip.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.demo.travel.dto.TripRequest;
import com.example.demo.travel.dto.TripResponse;
import com.example.demo.travel.enums.TravelCategory;

public interface TripService {

    TripResponse createTrip(TripRequest request);

    TripResponse generateAITrip(TripRequest request);

    TripResponse updateTrip(Long id, TripRequest request);

    String deleteTrip(Long id);

    List<TripResponse> getUserTrips();

    TripResponse getTripById(Long id);

    List<TripResponse> searchByDestination(String destination);

    List<TripResponse> getByCategory(TravelCategory category);

    Page<TripResponse> getAllTrips(int page, int size, String sortBy, String direction);
}