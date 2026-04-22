package com.ebay.flightbooking.dto;

import java.time.LocalDateTime;

public record BookingResponse(
        String bookingId,
        String flightNumber,
        String passengerName,
        int seatNumber,
        LocalDateTime bookingTime,
        String message
) {
}
