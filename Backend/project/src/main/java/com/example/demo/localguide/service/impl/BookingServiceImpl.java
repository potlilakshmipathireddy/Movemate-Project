package com.example.demo.localguide.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.localguide.dto.BookingRequest;
import com.example.demo.localguide.dto.BookingResponse;
import com.example.demo.localguide.dto.ReviewRequest;
import com.example.demo.localguide.entity.Guide;
import com.example.demo.localguide.entity.GuideBooking;
import com.example.demo.localguide.entity.GuideReview;
import com.example.demo.localguide.enums.BookingStatus;
import com.example.demo.localguide.repository.GuideBookingRepository;
import com.example.demo.localguide.repository.GuideRepository;
import com.example.demo.localguide.repository.GuideReviewRepository;
import com.example.demo.localguide.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

    private final GuideBookingRepository bookingRepository;
    private final GuideRepository guideRepository;
    private final GuideReviewRepository reviewRepository;

    public BookingServiceImpl(GuideBookingRepository bookingRepository,
                               GuideRepository guideRepository,
                               GuideReviewRepository reviewRepository) {
        this.bookingRepository = bookingRepository;
        this.guideRepository = guideRepository;
        this.reviewRepository = reviewRepository;
    }

    private String getCurrentUserEmail() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    private BookingResponse mapToResponse(GuideBooking booking) {
        BookingResponse res = new BookingResponse();
        res.setId(booking.getId());
        res.setGuideId(booking.getGuide().getId());
        res.setGuideName(booking.getGuide().getName());
        res.setUserEmail(booking.getUserEmail());
        res.setBookingDate(booking.getBookingDate());
        res.setStartTime(booking.getStartTime());
        res.setDurationHours(booking.getDurationHours());
        res.setMeetingLocation(booking.getMeetingLocation());
        res.setGuideFee(booking.getGuideFee());
        res.setPlatformFee(booking.getPlatformFee());
        res.setTaxes(booking.getTaxes());
        res.setTotalAmount(booking.getTotalAmount());
        res.setStatus(booking.getStatus());
        res.setCreatedAt(booking.getCreatedAt());
        return res;
    }

    @Override
    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        Guide guide = guideRepository.findById(request.getGuideId())
                .orElseThrow(() -> new RuntimeException("Guide not found with id: " + request.getGuideId()));

        if (!guide.getIsAvailable()) {
            throw new RuntimeException("Guide is currently unavailable for bookings");
        }

        List<GuideBooking> existingBookings = bookingRepository.findByGuideIdAndBookingDateAndStatusIn(
                guide.getId(),
                request.getBookingDate(),
                List.of(BookingStatus.PENDING, BookingStatus.CONFIRMED)
        );

        if (!existingBookings.isEmpty()) {
            throw new RuntimeException("Guide already has a pending or confirmed booking for this date");
        }

        Double guideFee = guide.getHourlyRate() * request.getDurationHours();
        Double platformFee = 50.0;
        Double taxes = guideFee * 0.05;
        Double totalAmount = guideFee + platformFee + taxes;

        GuideBooking booking = new GuideBooking();
        booking.setGuide(guide);
        booking.setUserEmail(getCurrentUserEmail());
        booking.setBookingDate(request.getBookingDate());
        booking.setStartTime(request.getStartTime());
        booking.setDurationHours(request.getDurationHours());
        booking.setMeetingLocation(request.getMeetingLocation());
        booking.setSpecialNotes(request.getSpecialNotes());
        booking.setGuideFee(guideFee);
        booking.setPlatformFee(platformFee);
        booking.setTaxes(taxes);
        booking.setTotalAmount(totalAmount);
        booking.setStatus(BookingStatus.PENDING);

        GuideBooking saved = bookingRepository.save(booking);
        return mapToResponse(saved);
    }

    @Override
    @Transactional
    public BookingResponse confirmBooking(Long bookingId) {
        GuideBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        booking.setStatus(BookingStatus.CONFIRMED);
        return mapToResponse(bookingRepository.save(booking));
    }

    @Override
    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {
        GuideBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        if (!booking.getUserEmail().equals(getCurrentUserEmail())) {
            throw new RuntimeException("Unauthorized cancellation request");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        return mapToResponse(bookingRepository.save(booking));
    }

    @Override
    @Transactional
    public BookingResponse completeBooking(Long bookingId) {
        GuideBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));

        booking.setStatus(BookingStatus.COMPLETED);
        return mapToResponse(bookingRepository.save(booking));
    }

    @Override
    public List<BookingResponse> getUserBookings() {
        return bookingRepository.findByUserEmail(getCurrentUserEmail()).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public BookingResponse getBookingById(Long bookingId) {
        GuideBooking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + bookingId));
        return mapToResponse(booking);
    }

    @Override
    @Transactional
    public String addReview(ReviewRequest reviewRequest) {
        GuideBooking booking = bookingRepository.findById(reviewRequest.getBookingId())
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + reviewRequest.getBookingId()));

        if (!booking.getUserEmail().equals(getCurrentUserEmail())) {
            throw new RuntimeException("You can only review your own bookings");
        }

        if (booking.getStatus() != BookingStatus.COMPLETED) {
            throw new RuntimeException("Reviews are allowed only after completing the service");
        }

        if (reviewRepository.existsByBookingId(booking.getId())) {
            throw new RuntimeException("Review already submitted for this booking");
        }

        Guide guide = booking.getGuide();

        GuideReview review = new GuideReview();
        review.setBooking(booking);
        review.setGuide(guide);
        review.setUserEmail(getCurrentUserEmail());
        review.setRating(reviewRequest.getRating());
        review.setComment(reviewRequest.getComment());

        reviewRepository.save(review);

        List<GuideReview> allReviews = reviewRepository.findByGuideId(guide.getId());
        double avgRating = allReviews.stream().mapToInt(GuideReview::getRating).average().orElse(0.0);

        guide.setRating(Math.round(avgRating * 10.0) / 10.0);
        guide.setTotalReviews(allReviews.size());
        guideRepository.save(guide);

        return "Review submitted successfully";
    }
}