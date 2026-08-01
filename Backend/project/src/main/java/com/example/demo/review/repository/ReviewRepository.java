package com.example.demo.review.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.review.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByTargetIdOrderByCreatedAtDesc(Long targetId);

    boolean existsByBookingId(Long bookingId);
}