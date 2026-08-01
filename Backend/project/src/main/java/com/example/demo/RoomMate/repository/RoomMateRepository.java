package com.example.demo.RoomMate.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.RoomMate.entity.Roommate;
import com.example.demo.RoomMate.enums.FoodPreference;
import com.example.demo.RoomMate.enums.Gender;
import com.example.demo.RoomMate.enums.Occupation;
import com.example.demo.entity.UserInfo;

public interface RoomMateRepository extends JpaRepository<Roommate, Long> {

    
	List<Roommate> findByUser(UserInfo user);

   
    List<Roommate> findByCity(String city);

    
    List<Roommate> findByAreaContainingIgnoreCase(String area);

    
    List<Roommate> findByGender(Gender gender);

   
    List<Roommate> findByOccupation(Occupation occupation);

    
    List<Roommate> findByFoodPreference(FoodPreference foodPreference);

   
    List<Roommate> findByBudgetBetween(Double minBudget, Double maxBudget);

    List<Roommate> findByBudgetLessThan(Double budget);

    List<Roommate> findByBudgetGreaterThan(Double budget);

    
    List<Roommate> findTop10ByOrderByCreatedAtDesc();

   
    Page<Roommate> findAll(Pageable pageable);
    long count();
  

}