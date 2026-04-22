package com.ebay.flightbooking.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import com.ebay.flightbooking.entity.Flight;

@Repository
public class FlightRepository {
    private final ConcurrentHashMap<String, Flight> store = new ConcurrentHashMap<>();

    public void save(Flight flight) {
        store.put(flight.getFlightNumber(), flight);
    }

    public Optional<Flight> findByFlightNumber(String flightNumber) {
        return Optional.ofNullable(store.get(flightNumber));
    }

    public List<Flight> findAll() {
        return new ArrayList<>(store.values());
    }
}
