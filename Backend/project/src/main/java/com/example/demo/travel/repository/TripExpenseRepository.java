package com.example.demo.travel.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.travel.entity.TripExpense;

@Repository
public interface TripExpenseRepository extends JpaRepository<TripExpense, Long> {

    Optional<TripExpense> findByTripId(Long tripId);

   
    void deleteByTripId(Long tripId);

    
    boolean existsByTripId(Long tripId);

    
    @Query("SELECT e FROM TripExpense e WHERE e.totalEstimatedCost > :maxCost")
    List<TripExpense> findExpensesExceedingBudget(@Param("maxCost") Double maxCost);
}