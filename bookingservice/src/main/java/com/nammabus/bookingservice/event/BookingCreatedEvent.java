package com.nammabus.bookingservice.event;

import java.io.Serializable;

public class BookingCreatedEvent implements Serializable {

    private Long bookingId;
    private Long userId;
    private Double amount;

    public BookingCreatedEvent() {}

    public BookingCreatedEvent(Long bookingId, Long userId, Double amount) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.amount = amount;
    }

    // getters and setters
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
