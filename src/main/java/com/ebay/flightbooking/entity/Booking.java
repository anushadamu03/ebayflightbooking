package com.ebay.flightbooking.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.Data;

@Data
public class Booking {
    private String bookingId;
    private String flightNumber;
    private String passengerName;
    private int seatNumber;
    private LocalDateTime bookingTime;

    public Booking(String flightNumber, String passengerName, int seatNumber) {
        this.bookingId = UUID.randomUUID().toString();
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.seatNumber = seatNumber;
        this.bookingTime = LocalDateTime.now();
    }
}
