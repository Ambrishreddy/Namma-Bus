package com.nammabus.bookingservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.nammabus.bookingservice.model.Booking;
import com.nammabus.bookingservice.service.BookingService;
import com.nammabus.bookingservice.kafka.BookingProducer;
import com.nammabus.bookingservice.event.BookingCreatedEvent;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final BookingProducer bookingProducer; // Kafka producer

    public BookingController(BookingService bookingService, BookingProducer bookingProducer) {
        this.bookingService = bookingService;
        this.bookingProducer = bookingProducer;
    }

    @PostMapping
    public Booking createBooking(@RequestBody Booking booking) {
        Booking savedBooking = bookingService.createBooking(booking);

        // publish event after saving
        BookingCreatedEvent event = new BookingCreatedEvent(
                savedBooking.getId(),
                savedBooking.getUserId(),
                savedBooking.getAmount()
        );
        bookingProducer.sendBookingEvent(event);

        return savedBooking;
    }

    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "Booking deleted successfully!";
    }
}
