package com.example.demo.travel.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.travel.entity.Trip;
import com.example.demo.travel.enums.TravelCategory;

@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByUserEmail(String userEmail);

    List<Trip> findByDestinationContainingIgnoreCase(String destination);

    List<Trip> findByCategory(TravelCategory category);


    List<Trip> findByUserEmailAndCategory(String userEmail, TravelCategory category);

    List<Trip> findByUserEmailAndDestinationContainingIgnoreCase(String userEmail, String destination);

    List<Trip> findByUserEmailAndStartDateGreaterThanEqual(String userEmail, LocalDate currentDate);

    Page<Trip> findByUserEmail(String userEmail, Pageable pageable);
}