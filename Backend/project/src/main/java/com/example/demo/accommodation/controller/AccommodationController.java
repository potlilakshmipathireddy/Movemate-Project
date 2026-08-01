package com.example.demo.accommodation.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.demo.accommodation.dto.AccommodationRequest;
import com.example.demo.accommodation.dto.AccommodationResponse;
import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;
import com.example.demo.accommodation.service.AccommodationService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accommodations")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_OWNER', 'ROLE_ADMIN')")
    public AccommodationResponse addAccommodation(
            @Valid @RequestBody AccommodationRequest request) {
        return accommodationService.addAccommodation(request);
    }

    // Update Accommodation - Only Owners
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_OWNER', 'ROLE_ADMIN')")
    public AccommodationResponse updateAccommodation(
            @PathVariable Long id,
            @Valid @RequestBody AccommodationRequest request) {
        return accommodationService.updateAccommodation(id, request);
    }

    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_OWNER', 'ROLE_ADMIN')")
    public String deleteAccommodation(
            @PathVariable Long id) {
        return accommodationService.deleteAccommodation(id);
    }

    // Get My Created Accommodations - Only Owners
    @GetMapping("/my")
    @PreAuthorize("hasAuthority('ROLE_OWNER')")
    public List<AccommodationResponse> getMyAccommodations() {
        return accommodationService.getOwnerAccommodations();
    }


    // Get All Accommodations
    @GetMapping
    public List<AccommodationResponse> getAllAccommodations() {
        return accommodationService.getAllAccommodations();
    }

    // Get Accommodation By Id
    @GetMapping("/{id}")
    public AccommodationResponse getAccommodationById(
            @PathVariable Long id) {
        return accommodationService.getAccommodationById(id);
    }

    // Search By City
    @GetMapping("/city/{city}")
    public List<AccommodationResponse> getByCity(
            @PathVariable String city) {
        return accommodationService.getByCity(city);
    }

    // Search By Gender
    @GetMapping("/gender/{gender}")
    public List<AccommodationResponse> getByGender(
            @PathVariable Gender gender) {
        return accommodationService.getByGender(gender);
    }

    // Search By Room Type
    @GetMapping("/roomType/{roomType}")
    public List<AccommodationResponse> getByRoomType(
            @PathVariable RoomType roomType) {
        return accommodationService.getByRoomType(roomType);
    }

    // Search By AC / NON-AC
    @GetMapping("/type/{type}")
    public List<AccommodationResponse> getByAccommodationType(
            @PathVariable AccommodationType type) {
        return accommodationService.getByAccommodationType(type);
    }

    // Rent Between
    @GetMapping("/rent")
    public List<AccommodationResponse> getByRentRange(
            @RequestParam Double minRent,
            @RequestParam Double maxRent) {
        return accommodationService.getByRentRange(minRent, maxRent);
    }

    // Search Area
    @GetMapping("/area/{area}")
    public List<AccommodationResponse> searchByArea(
            @PathVariable String area) {
        return accommodationService.searchByArea(area);
    }

    // City + Area
    @GetMapping("/search")
    public List<AccommodationResponse> getByCityAndArea(
            @RequestParam String city,
            @RequestParam String area) {
        return accommodationService.getByCityAndArea(city, area);
    }

    // Latest 10
    @GetMapping("/latest")
    public List<AccommodationResponse> getLatestAccommodations() {
        return accommodationService.getLatestAccommodations();
    }

    // Pagination
    @GetMapping("/page")
    public Page<AccommodationResponse> getAllAccommodations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {
        return accommodationService.getAllAccommodations(page, size, sortBy, direction);
    }
}