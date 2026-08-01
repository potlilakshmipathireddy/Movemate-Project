package com.example.demo.travel.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.travel.entity.TripExpense;
import com.example.demo.travel.repository.TripExpenseRepository;

@RestController
@RequestMapping("/api/expenses")
public class TripExpenseController {

    private final TripExpenseRepository expenseRepository;

    public TripExpenseController(TripExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Get expense summary by trip ID
    @GetMapping("/trip/{tripId}")
    public ResponseEntity<TripExpense> getExpenseByTripId(@PathVariable Long tripId) {
        TripExpense expense = expenseRepository.findByTripId(tripId)
                .orElseThrow(() -> new RuntimeException("Expense summary not found for trip id: " + tripId));
        return ResponseEntity.ok(expense);
    }
}