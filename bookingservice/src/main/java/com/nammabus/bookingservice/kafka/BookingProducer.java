package com.nammabus.bookingservice.kafka;

import com.nammabus.bookingservice.event.BookingCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BookingProducer {

    private final KafkaTemplate<String, BookingCreatedEvent> kafkaTemplate;

    public BookingProducer(KafkaTemplate<String, BookingCreatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendBookingEvent(BookingCreatedEvent event) {
        kafkaTemplate.send("booking-events", event);
        System.out.println("📤 Sent Booking Event to Kafka: " + event.getBookingId());
    }
}
