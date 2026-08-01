package com.example.demo.accommodation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.accommodation.dto.AccommodationResponse;
import com.example.demo.accommodation.entity.Accommodation;
import com.example.demo.accommodation.enums.AccommodationType;
import com.example.demo.accommodation.enums.Gender;
import com.example.demo.accommodation.enums.RoomType;

@Repository
public interface AccommodationRepository extends JpaRepository<Accommodation, Long> {

    
    List<Accommodation> findByCity(String city);

    
    List<Accommodation> findByGender(Gender gender);

    
    List<Accommodation> findByRoomType(RoomType roomType);

    
    List<Accommodation> findByAccommodationType(AccommodationType accommodationType);

    
    List<Accommodation> findByRentBetween(Double minRent, Double maxRent);

    
    List<Accommodation> findByRentLessThan(Double rent);

    
    List<Accommodation> findByRentGreaterThan(Double rent);

    
    List<Accommodation> findByCityAndGender(String city, Gender gender);

    
    List<Accommodation> findByCityAndArea(String city, String area);

    
    List<Accommodation> findByAreaContainingIgnoreCase(String area);

    
    List<Accommodation> findByWifiAvailableTrue();

    
    List<Accommodation> findByParkingAvailableTrue();

    
    List<Accommodation> findByFoodAvailableTrue();

    
    List<Accommodation> findByAttachedBathroomTrue();

    
    List<Accommodation> findByOwnerEmail(String ownerEmail);

    
    List<Accommodation> findTop10ByOrderByCreatedAtDesc();
  
   
}