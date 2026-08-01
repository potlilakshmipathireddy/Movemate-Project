package com.example.demo.localguide.service;

import java.util.List;

import com.example.demo.localguide.dto.BookingRequest;
import com.example.demo.localguide.dto.BookingResponse;
import com.example.demo.localguide.dto.ReviewRequest;

public interface BookingService {

    BookingResponse createBooking(BookingRequest request);

    BookingResponse confirmBooking(Long bookingId);

    BookingResponse cancelBooking(Long bookingId);

    BookingResponse completeBooking(Long bookingId);

    List<BookingResponse> getUserBookings();

    BookingResponse getBookingById(Long bookingId);

    String addReview(ReviewRequest reviewRequest);
}