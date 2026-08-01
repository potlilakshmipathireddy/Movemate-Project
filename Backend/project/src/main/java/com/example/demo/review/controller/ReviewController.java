package com.example.demo.review.controller;

import java.util.List;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.example.demo.review.entity.Review;
import com.example.demo.review.repository.ReviewRepository;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class ReviewController {

    private final ReviewRepository repository;

    public ReviewController(ReviewRepository repository) {
        this.repository = repository;
    }

    // Submit a quick review (Optional comment)
    @PostMapping
    public String addReview(@RequestBody Review review) {
        if (repository.existsByBookingId(review.getBookingId())) {
            return "Error: Review already submitted for this booking!";
        }
        
        String userEmail = SecurityContextHolder.getContext().getAuthentication().getName();
        review.setUserEmail(userEmail);
        repository.save(review);
        return "Review submitted successfully!";
    }

    // Get all reviews for a guide or attraction
    @GetMapping("/target/{targetId}")
    public List<Review> getReviewsByTarget(@PathVariable Long targetId) {
        return repository.findByTargetIdOrderByCreatedAtDesc(targetId);
    }
}