package com.ebay.flightbooking.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Flight {
    private String flightNumber;
    private int totalSeats;
    private int bookedSeats;

    public int availableSeats() {
        return totalSeats - bookedSeats;
    }

    public boolean hasAvailableSeats() {
        return availableSeats() > 0;
    }
}
