package com.utkarsh.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.utkarsh.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}