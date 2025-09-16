package com.nammabus.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nammabus.bookingservice.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    // We can add custom query methods later if needed
}
