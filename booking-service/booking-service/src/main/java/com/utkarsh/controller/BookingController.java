package com.utkarsh.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.utkarsh.dto.BookingRequest;
import com.utkarsh.entity.Booking;
import com.utkarsh.service.BookingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService service;
    
    public BookingController(BookingService service) {
    	this.service =service;
		// TODO Auto-generated constructor stub
	}

    // ✅ Create Booking
    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody BookingRequest request) {
        return ResponseEntity.ok(service.createBooking(request));
    }

    // ✅ Cancel Booking
    @PutMapping("/cancel/{id}")
    public ResponseEntity<Booking> cancel(@PathVariable Long id) {
        return ResponseEntity.ok(service.cancelBooking(id));
    }

    // ✅ Get All Bookings (FIXED)
    @GetMapping
    public ResponseEntity<List<Booking>> getAll() {
        return ResponseEntity.ok(service.getAllBookings());
    }

    // ✅ Get Booking By ID (NEW - IMPORTANT)
    @GetMapping("/{id}")
    public ResponseEntity<Booking> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBookingById(id));
    }
}