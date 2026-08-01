package com.example.demo.accommodation.service;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.accommodation.dto.AccommodationRequest;
import com.example.demo.accommodation.dto.AccommodationResponse;
import com.example.demo.accommodation.entity.Accommodation;
import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;
import com.example.demo.accommodation.repository.AccommodationRepository;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.exception.UnauthorizedException;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepository;

    public AccommodationService(AccommodationRepository accommodationRepository) {
        this.accommodationRepository = accommodationRepository;
    }
    public AccommodationResponse addAccommodation(AccommodationRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Accommodation accommodation = new Accommodation();

        accommodation.setTitle(request.getTitle());
        accommodation.setDescription(request.getDescription());
        accommodation.setCity(request.getCity());
        accommodation.setArea(request.getArea());
        accommodation.setAddress(request.getAddress());
        accommodation.setRent(request.getRent());

        accommodation.setGender(request.getGender());
        accommodation.setRoomType(request.getRoomType());
        accommodation.setAccommodationType(request.getAccommodationType());

        accommodation.setAvailableBeds(request.getAvailableBeds());

        accommodation.setOwnerName(request.getOwnerName());
        accommodation.setOwnerContactNumber(request.getOwnerContactNumber());

        accommodation.setImageUrl(request.getImageUrl());

        accommodation.setWifiAvailable(request.isWifiAvailable());
        accommodation.setParkingAvailable(request.isParkingAvailable());
        accommodation.setFoodAvailable(request.isFoodAvailable());
        accommodation.setAttachedBathroom(request.isAttachedBathroom());

        // Logged in owner's email
        accommodation.setOwnerEmail(email);

        Accommodation savedAccommodation =
                accommodationRepository.save(accommodation);

        return mapToResponse(savedAccommodation);
    }
    private AccommodationResponse mapToResponse(Accommodation accommodation) {

        AccommodationResponse response = new AccommodationResponse();

        response.setId(accommodation.getId());
        response.setTitle(accommodation.getTitle());
        response.setDescription(accommodation.getDescription());
        response.setCity(accommodation.getCity());
        response.setArea(accommodation.getArea());
        response.setAddress(accommodation.getAddress());
        response.setRent(accommodation.getRent());

        response.setGender(accommodation.getGender());
        response.setRoomType(accommodation.getRoomType());
        response.setAccommodationType(accommodation.getAccommodationType());

        response.setAvailableBeds(accommodation.getAvailableBeds());

        response.setOwnerName(accommodation.getOwnerName());
        response.setOwnerContactNumber(accommodation.getOwnerContactNumber());
        response.setOwnerEmail(accommodation.getOwnerEmail());

        response.setImageUrl(accommodation.getImageUrl());

        response.setWifiAvailable(accommodation.isWifiAvailable());
        response.setParkingAvailable(accommodation.isParkingAvailable());
        response.setFoodAvailable(accommodation.isFoodAvailable());
        response.setAttachedBathroom(accommodation.isAttachedBathroom());

        response.setCreatedAt(accommodation.getCreatedAt());

        return response;
    }
    public List<AccommodationResponse> getAllAccommodations() {

        List<Accommodation> accommodations =
                accommodationRepository.findAll();

        return accommodations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public AccommodationResponse getAccommodationById(Long id) {

        Accommodation accommodation = accommodationRepository
                .findById(id)
                .orElseThrow(() ->
                new ResourceNotFoundException("Accommodation not found with id : " + id));
        return mapToResponse(accommodation);
    }
    public AccommodationResponse updateAccommodation(Long id, AccommodationRequest request) {

        Accommodation accommodation = accommodationRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Accommodation not found with id : " + id));

        // Logged-in user's email
        String loggedInEmail = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // Check ownership
        if (!accommodation.getOwnerEmail().equals(loggedInEmail)) {
            throw new UnauthorizedException(
                    "You are not authorized to update this accommodation.");
        }

        // Update editable fields
        accommodation.setTitle(request.getTitle());
        accommodation.setDescription(request.getDescription());
        accommodation.setCity(request.getCity());
        accommodation.setArea(request.getArea());
        accommodation.setAddress(request.getAddress());
        accommodation.setRent(request.getRent());

        accommodation.setGender(request.getGender());
        accommodation.setRoomType(request.getRoomType());
        accommodation.setAccommodationType(request.getAccommodationType());

        accommodation.setAvailableBeds(request.getAvailableBeds());

        accommodation.setOwnerName(request.getOwnerName());
        accommodation.setOwnerContactNumber(request.getOwnerContactNumber());

        accommodation.setImageUrl(request.getImageUrl());

        accommodation.setWifiAvailable(request.isWifiAvailable());
        accommodation.setParkingAvailable(request.isParkingAvailable());
        accommodation.setFoodAvailable(request.isFoodAvailable());
        accommodation.setAttachedBathroom(request.isAttachedBathroom());

        Accommodation updatedAccommodation = accommodationRepository.save(accommodation);

        return mapToResponse(updatedAccommodation);
    }   
    public String deleteAccommodation(Long id) {

        Accommodation accommodation = accommodationRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Accommodation not found with id : " + id));

        // Logged-in user's email
        String loggedInEmail = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        // Check ownership
        if (!accommodation.getOwnerEmail().equals(loggedInEmail)) {
            throw new UnauthorizedException(
                    "You are not authorized to delete this accommodation.");
        }

        accommodationRepository.delete(accommodation);

        return "Accommodation deleted successfully.";
    }
    public List<AccommodationResponse> getByCity(String city) {

        return accommodationRepository.findByCity(city)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByGender(Gender gender) {

        return accommodationRepository.findByGender(gender)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByRoomType(RoomType roomType) {

        return accommodationRepository.findByRoomType(roomType)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByAccommodationType(AccommodationType type) {

        return accommodationRepository.findByAccommodationType(type)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByRentRange(Double minRent, Double maxRent) {

        return accommodationRepository.findByRentBetween(minRent, maxRent)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByRentLessThan(Double rent) {

        return accommodationRepository.findByRentLessThan(rent)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByRentGreaterThan(Double rent) {

        return accommodationRepository.findByRentGreaterThan(rent)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getByCityAndArea(String city, String area) {

        return accommodationRepository.findByCityAndArea(city, area)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> searchByArea(String area) {

        return accommodationRepository.findByAreaContainingIgnoreCase(area)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getWifiAvailable() {

        return accommodationRepository.findByWifiAvailableTrue()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getParkingAvailable() {

        return accommodationRepository.findByParkingAvailableTrue()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getAttachedBathroomAvailable() {

        return accommodationRepository.findByAttachedBathroomTrue()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getOwnerAccommodations() {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return accommodationRepository.findByOwnerEmail(email)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public List<AccommodationResponse> getLatestAccommodations() {

        return accommodationRepository.findTop10ByOrderByCreatedAtDesc()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    public Page<AccommodationResponse> getAllAccommodations(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        PageRequest pageable = PageRequest.of(page, size, sort);

        Page<Accommodation> accommodations =
                accommodationRepository.findAll(pageable);

        return accommodations.map(this::mapToResponse);
    }
    public List<AccommodationResponse> getFoodAvailable() {

        return accommodationRepository.findByFoodAvailableTrue()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
}