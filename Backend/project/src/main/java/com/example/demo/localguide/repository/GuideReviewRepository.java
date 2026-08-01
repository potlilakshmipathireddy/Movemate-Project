package com.example.demo.localguide.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.localguide.entity.GuideReview;

@Repository
public interface GuideReviewRepository extends JpaRepository<GuideReview, Long> {

    List<GuideReview> findByGuideId(Long guideId);

    boolean existsByBookingId(Long bookingId);
}