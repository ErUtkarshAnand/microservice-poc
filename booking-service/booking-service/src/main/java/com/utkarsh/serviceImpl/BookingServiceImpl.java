package com.utkarsh.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.utkarsh.client.UserClient;
import com.utkarsh.dto.BookingRequest;
import com.utkarsh.dto.UserResponse;
import com.utkarsh.entity.Booking;
import com.utkarsh.entity.BookingStatus;
import com.utkarsh.exception.BookingNotFoundException;
import com.utkarsh.repositry.BookingRepository;
import com.utkarsh.service.BookingService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository repo;
    private final UserClient userClient;
    
    public BookingServiceImpl(BookingRepository repo,UserClient userClient) {
    	this.repo=repo;
    	this.userClient=userClient;
		// TODO Auto-generated constructor stub
	}

    private static final String USER_SERVICE = "userService";

    @Override
    @CircuitBreaker(name = USER_SERVICE, fallbackMethod = "createBookingFallback")
    public Booking createBooking(BookingRequest request) {

        System.out.println("Calling USER-SERVICE...");

        UserResponse user = userClient.getUser(request.getUserId());

        System.out.println("User response: " + user);

        if (user == null) {
            throw new RuntimeException("User not found");
        }

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setPropertyName(request.getPropertyName());
        booking.setStatus(BookingStatus.BOOKED);

        return repo.save(booking);
    }

    public Booking createBookingFallback(BookingRequest request, Exception ex) {

        System.out.println("Fallback triggered due to: " + ex.getMessage());

        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setPropertyName(request.getPropertyName());
        booking.setStatus(BookingStatus.CANCELLED);

        return booking;
    }

    @Override
    public Booking cancelBooking(Long id) {
        Booking booking = repo.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));

        booking.setStatus(BookingStatus.CANCELLED);
        return repo.save(booking);
    }

    @Override
    public List<Booking> getAllBookings() {
        return repo.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new BookingNotFoundException("Booking not found"));
    }
}