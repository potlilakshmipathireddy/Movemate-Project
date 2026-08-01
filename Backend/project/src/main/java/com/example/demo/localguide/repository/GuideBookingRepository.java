package com.example.demo.localguide.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.localguide.entity.GuideBooking;
import com.example.demo.localguide.enums.BookingStatus;

@Repository
public interface GuideBookingRepository extends JpaRepository<GuideBooking, Long> {

    List<GuideBooking> findByUserEmail(String userEmail);

    List<GuideBooking> findByGuideId(Long guideId);

    List<GuideBooking> findByGuideIdAndBookingDateAndStatusIn(
            Long guideId, LocalDate bookingDate, List<BookingStatus> statuses);
}