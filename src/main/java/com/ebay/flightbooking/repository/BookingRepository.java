package com.ebay.flightbooking.repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.ebay.flightbooking.entity.Booking;

@Repository
public class BookingRepository {
    private final ConcurrentHashMap<String, Booking> store = new ConcurrentHashMap<>();

    public void save(Booking booking) {
        store.put(booking.getBookingId(), booking);
    }

    public Optional<Booking> findByBookingId(String id) {
        return Optional.ofNullable(store.get(id));
    }
}
