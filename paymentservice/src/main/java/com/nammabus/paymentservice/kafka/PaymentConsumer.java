package com.nammabus.paymentservice.kafka;

import com.nammabus.paymentservice.event.BookingCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentConsumer {

    @KafkaListener(topics = "booking-events", groupId = "payment-group")
    public void consumeBookingEvent(BookingCreatedEvent event) {
        System.out.println("📥 Received Booking Event: " + event.getBookingId());

        // Here, implement payment processing logic
        processPayment(event);
    }

    private void processPayment(BookingCreatedEvent event) {
        // Example: simple print, in real app update DB, call payment gateway, etc.
        System.out.println("💰 Processing payment for Booking ID: " + event.getBookingId()
                + ", Amount: " + event.getAmount() + ", User ID: " + event.getUserId());
    }
}
