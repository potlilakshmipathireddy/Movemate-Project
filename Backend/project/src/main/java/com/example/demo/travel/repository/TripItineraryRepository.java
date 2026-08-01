package com.example.demo.travel.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.travel.entity.TripItinerary;

@Repository
public interface TripItineraryRepository extends JpaRepository<TripItinerary, Long> {

    List<TripItinerary> findByTripId(Long tripId);

  
    List<TripItinerary> findByTripIdAndDayNumber(Long tripId, Integer dayNumber);

    
    List<TripItinerary> findByTripIdOrderByDayNumberAsc(Long tripId);

    
    void deleteByTripId(Long tripId);
}