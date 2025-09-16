package com.nammabus.bookingservice.model;

import javax.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;   // NEW
    private Double amount; // NEW

    private String passengerName;
    private String busNumber;
    private String seatNumber;
    private String status;

    public Booking() {}

    public Booking(Long userId, Double amount, String passengerName, String busNumber, String seatNumber, String status) {
        this.userId = userId;
        this.amount = amount;
        this.passengerName = passengerName;
        this.busNumber = busNumber;
        this.seatNumber = seatNumber;
        this.status = status;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }

    public String getBusNumber() { return busNumber; }
    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
