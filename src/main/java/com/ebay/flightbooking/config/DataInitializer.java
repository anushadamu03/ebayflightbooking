package com.ebay.flightbooking.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ebay.flightbooking.entity.Flight;
import com.ebay.flightbooking.repository.FlightRepository;

@Component
public class DataInitializer implements CommandLineRunner {
    private final FlightRepository flightRepository;

    public DataInitializer(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public void run(String... args) {
        flightRepository.save(new Flight("AI101", 2, 0));
        flightRepository.save(new Flight("6E202", 150, 0));
        flightRepository.save(new Flight("UK303", 1, 0));
    }
}
