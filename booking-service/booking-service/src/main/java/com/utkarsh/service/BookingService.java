package com.utkarsh.service;

import java.util.List;

import com.utkarsh.dto.BookingRequest;
import com.utkarsh.entity.Booking;

public interface BookingService {

    // Create booking
    Booking createBooking(BookingRequest request);

    // Cancel booking
    Booking cancelBooking(Long id);

    // Get all bookings
    List<Booking> getAllBookings();

    // Get booking by ID
    Booking getBookingById(Long id);
}