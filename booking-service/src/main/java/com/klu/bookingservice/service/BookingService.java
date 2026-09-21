package com.klu.bookingservice.service;

import com.klu.bookingservice.dto.BookingRequest;
import com.klu.bookingservice.dto.BookingResponse;
import com.klu.bookingservice.dto.RevenueResponse;

import java.util.List;

public interface BookingService {

    BookingResponse bookTickets(BookingRequest request, String token);

    BookingResponse getBookingById(Long id);

    List<BookingResponse> getBookingsByUserId(Long userId);

    List<BookingResponse> getBookingHistory();

    BookingResponse cancelBooking(Long id, String token);

    RevenueResponse getManagerRevenue();
}
