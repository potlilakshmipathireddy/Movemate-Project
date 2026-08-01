package com.example.demo.travel.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.travel.entity.TripItinerary;
import com.example.demo.travel.repository.TripItineraryRepository;

@RestController
@RequestMapping("/api/itineraries")
public class TripItineraryController {

    private final TripItineraryRepository itineraryRepository;

    public TripItineraryController(TripItineraryRepository itineraryRepository) {
        this.itineraryRepository = itineraryRepository;
    }

    // Get all itineraries for a specific trip ID
    @GetMapping("/trip/{tripId}")
    public ResponseEntity<List<TripItinerary>> getItinerariesByTripId(@PathVariable Long tripId) {
        List<TripItinerary> itineraries = itineraryRepository.findByTripIdOrderByDayNumberAsc(tripId);
        return ResponseEntity.ok(itineraries);
    }

    // Add a new itinerary activity item
    @PostMapping
    public ResponseEntity<TripItinerary> addItineraryItem(@RequestBody TripItinerary itinerary) {
        TripItinerary savedItinerary = itineraryRepository.save(itinerary);
        return ResponseEntity.ok(savedItinerary);
    }

    // Delete an itinerary activity item by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItineraryItem(@PathVariable Long id) {
        if (!itineraryRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        itineraryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}