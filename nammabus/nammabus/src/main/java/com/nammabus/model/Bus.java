package com.nammabus.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Bus {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long busId;           // Primary key

    private String busNumber;     // e.g., KA-01-AB-1234
    private String busName;       // e.g., Red Bus Express
    private int seatCapacity;     // Total number of seats
    private String source;        // Starting location
    private String destination;   // Ending location
    
    public Bus() {
    }

    public Bus(Long busId, String busNumber, String busName, int seatCapacity, String source, String destination) {
		super();
		this.busId = busId;
		this.busNumber = busNumber;
		this.busName = busName;
		this.seatCapacity = seatCapacity;
		this.source = source;
		this.destination = destination;
	}
    
	public Long getBusId() {
		return busId;
	}
	public void setBusId(Long busId) {
		this.busId = busId;
	}
	public String getBusNumber() {
		return busNumber;
	}
	public void setBusNumber(String busNumber) {
		this.busNumber = busNumber;
	}
	public String getBusName() {
		return busName;
	}
	public void setBusName(String busName) {
		this.busName = busName;
	}
	public int getSeatCapacity() {
		return seatCapacity;
	}
	public void setSeatCapacity(int seatCapacity) {
		this.seatCapacity = seatCapacity;
	}
	public String getSource() {
		return source;
	}
	public void setSource(String source) {
		this.source = source;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
    
    
}
