package com.example.demo.travel.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.travel.dto.TripRequest;
import com.example.demo.travel.dto.TripResponse;
import com.example.demo.travel.enums.TravelCategory;
import com.example.demo.trip.service.TripService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    
    @PostMapping
    public ResponseEntity<TripResponse> createTrip(@Valid @RequestBody TripRequest request) {
        TripResponse response = tripService.createTrip(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    
    @PostMapping("/ai-generate")
    public ResponseEntity<TripResponse> generateAITrip(@Valid @RequestBody TripRequest request) {
        TripResponse response = tripService.generateAITrip(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

   
    @PutMapping("/{id}")
    public ResponseEntity<TripResponse> updateTrip(@PathVariable Long id, @Valid @RequestBody TripRequest request) {
        TripResponse response = tripService.updateTrip(id, request);
        return ResponseEntity.ok(response);
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTrip(@PathVariable Long id) {
        String message = tripService.deleteTrip(id);
        return ResponseEntity.ok(message);
    }

    
    @GetMapping("/my-trips")
    public ResponseEntity<List<TripResponse>> getUserTrips() {
        List<TripResponse> trips = tripService.getUserTrips();
        return ResponseEntity.ok(trips);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<TripResponse> getTripById(@PathVariable Long id) {
        TripResponse response = tripService.getTripById(id);
        return ResponseEntity.ok(response);
    }

    
    @GetMapping("/search")
    public ResponseEntity<List<TripResponse>> searchByDestination(@RequestParam String destination) {
        List<TripResponse> trips = tripService.searchByDestination(destination);
        return ResponseEntity.ok(trips);
    }

    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<TripResponse>> getByCategory(@PathVariable TravelCategory category) {
        List<TripResponse> trips = tripService.getByCategory(category);
        return ResponseEntity.ok(trips);
    }

    
    @GetMapping
    public ResponseEntity<Page<TripResponse>> getAllTrips(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "startDate") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {
        Page<TripResponse> tripPage = tripService.getAllTrips(page, size, sortBy, direction);
        return ResponseEntity.ok(tripPage);
    }
}