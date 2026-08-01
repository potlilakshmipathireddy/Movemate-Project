package com.example.demo.travel.service.impl;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.demo.travel.dto.TripRequest;
import com.example.demo.travel.dto.TripResponse;
import com.example.demo.travel.entity.Trip;
import com.example.demo.travel.entity.TripExpense;
import com.example.demo.travel.entity.TripItinerary;
import com.example.demo.travel.enums.TravelCategory;
import com.example.demo.travel.repository.TripRepository;
import com.example.demo.trip.service.TripService;

@Service
public class TripServiceImpl implements TripService {

    private final TripRepository tripRepository;

    public TripServiceImpl(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    private String getCurrentUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private TripResponse mapToResponse(Trip trip) {
        TripResponse response = new TripResponse();
        response.setId(trip.getId());
        response.setDestination(trip.getDestination());
        response.setStartDate(trip.getStartDate());
        response.setEndDate(trip.getEndDate());
        
        long days = ChronoUnit.DAYS.between(trip.getStartDate(), trip.getEndDate()) + 1;
        response.setDurationDays((int) days);
        
        response.setNumberOfTravelers(trip.getNumberOfTravelers());
        response.setTotalBudget(trip.getTotalBudget());
        response.setBudgetRange(trip.getBudgetRange());
        response.setCategory(trip.getCategory());
        response.setTransportationPreference(trip.getTransportationPreference());
        response.setAccommodationPreference(trip.getAccommodationPreference());
        response.setFoodPreference(trip.getFoodPreference());
        response.setUserEmail(trip.getUserEmail());
        response.setCreatedAt(trip.getCreatedAt());

        if (trip.getItineraries() != null) {
            List<TripResponse.ItineraryDTO> itineraryDTOs = trip.getItineraries().stream()
                    .map(it -> new TripResponse.ItineraryDTO(
                            it.getId(),
                            it.getDayNumber(),
                            it.getTimeSlot(),
                            it.getTitle(),
                            it.getCategory(),
                            it.getCost()))
                    .collect(Collectors.toList());
            response.setItineraries(itineraryDTOs);
        }

        if (trip.getExpenseSummary() != null) {
            TripExpense exp = trip.getExpenseSummary();
            response.setExpenseSummary(new TripResponse.ExpenseSummaryDTO(
                    exp.getAccommodationCost(),
                    exp.getFoodCost(),
                    exp.getTransportCost(),
                    exp.getTicketsCost(),
                    exp.getShoppingCost(),
                    exp.getTotalEstimatedCost()));
        }

        return response;
    }

    private void generateMockItineraryAndExpenses(Trip trip) {
        long days = ChronoUnit.DAYS.between(trip.getStartDate(), trip.getEndDate()) + 1;
        if (days > 30) {
            throw new RuntimeException("Maximum allowed trip duration is 30 days");
        }

        for (int i = 1; i <= days; i++) {
            TripItinerary itinerary1 = new TripItinerary(
                    i,
                    "09:00 AM",
                    "Explore key attraction/landmark in " + trip.getDestination(),
                    "Sightseeing",
                    150.0
            );
            trip.addItinerary(itinerary1);

            TripItinerary itinerary2 = new TripItinerary(
                    i,
                    "01:00 PM",
                    "Local cuisine experience at popular restaurant",
                    "Food",
                    300.0
            );
            trip.addItinerary(itinerary2);
        }

        Double budget = trip.getTotalBudget();
        Double accommodationCost = budget * 0.40;
        Double foodCost = budget * 0.20;
        Double transportCost = budget * 0.20;
        Double ticketsCost = budget * 0.10;
        Double shoppingCost = budget * 0.10;

        TripExpense expense = new TripExpense(
                accommodationCost, foodCost, transportCost, ticketsCost, shoppingCost, budget
        );
        trip.setExpenseSummary(expense);
    }

    @Override
    public TripResponse createTrip(TripRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date cannot be before start date");
        }

        Trip trip = new Trip();
        trip.setDestination(request.getDestination());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setNumberOfTravelers(request.getNumberOfTravelers());
        trip.setTotalBudget(request.getTotalBudget());
        trip.setBudgetRange(request.getBudgetRange());
        trip.setCategory(request.getCategory());
        trip.setTransportationPreference(request.getTransportationPreference());
        trip.setAccommodationPreference(request.getAccommodationPreference());
        trip.setFoodPreference(request.getFoodPreference());
        trip.setUserEmail(getCurrentUserEmail());

        generateMockItineraryAndExpenses(trip);

        Trip saved = tripRepository.save(trip);
        return mapToResponse(saved);
    }

    @Override
    public TripResponse generateAITrip(TripRequest request) {
        return createTrip(request);
    }

    @Override
    public TripResponse updateTrip(Long id, TripRequest request) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found with id: " + id));

        if (!trip.getUserEmail().equals(getCurrentUserEmail())) {
            throw new RuntimeException("You are not authorized to update this trip");
        }

        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date cannot be before start date");
        }

        trip.setDestination(request.getDestination());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setNumberOfTravelers(request.getNumberOfTravelers());
        trip.setTotalBudget(request.getTotalBudget());
        trip.setBudgetRange(request.getBudgetRange());
        trip.setCategory(request.getCategory());
        trip.setTransportationPreference(request.getTransportationPreference());
        trip.setAccommodationPreference(request.getAccommodationPreference());
        trip.setFoodPreference(request.getFoodPreference());

        trip.getItineraries().clear();
        generateMockItineraryAndExpenses(trip);

        Trip updated = tripRepository.save(trip);
        return mapToResponse(updated);
    }

    @Override
    public String deleteTrip(Long id) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found with id: " + id));

        if (!trip.getUserEmail().equals(getCurrentUserEmail())) {
            throw new RuntimeException("You are not authorized to delete this trip");
        }

        tripRepository.delete(trip);
        return "Trip deleted successfully with id: " + id;
    }

    @Override
    public List<TripResponse> getUserTrips() {
        return tripRepository.findByUserEmail(getCurrentUserEmail()).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TripResponse getTripById(Long id) {
        Trip trip = tripRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Trip not found with id: " + id));
        return mapToResponse(trip);
    }

    @Override
    public List<TripResponse> searchByDestination(String destination) {
        return tripRepository.findByDestinationContainingIgnoreCase(destination).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TripResponse> getByCategory(TravelCategory category) {
        return tripRepository.findByCategory(category).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Page<TripResponse> getAllTrips(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase(Sort.Direction.ASC.name())
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return tripRepository.findAll(pageable).map(this::mapToResponse);
    }
}