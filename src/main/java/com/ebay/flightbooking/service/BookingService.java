package com.ebay.flightbooking.service;

import org.springframework.stereotype.Service;

import com.ebay.flightbooking.dto.CreateBookingRequest;
import com.ebay.flightbooking.entity.Booking;
import com.ebay.flightbooking.entity.Flight;
import com.ebay.flightbooking.exception.FlightNotFoundException;
import com.ebay.flightbooking.exception.NoSeatsAvailableException;
import com.ebay.flightbooking.repository.BookingRepository;
import com.ebay.flightbooking.repository.FlightRepository;

@Service
public class BookingService {
    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public BookingService(FlightRepository flightRepository, BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    public Booking bookSeat(CreateBookingRequest request) {
        Flight flight = flightRepository.findByFlightNumber(request.getFlightNumber())
                .orElseThrow(() -> new FlightNotFoundException(request.getFlightNumber()));

        int seatNumber;
        synchronized (flight) {
            if (!flight.hasAvailableSeats()) {
                throw new NoSeatsAvailableException(request.getFlightNumber());
            }

            flight.setBookedSeats(flight.getBookedSeats() + 1);
            seatNumber = flight.getBookedSeats();
        }

        Booking booking = new Booking(
                request.getFlightNumber(),
                request.getPassengerName(),
                seatNumber
        );
        bookingRepository.save(booking);
        return booking;
    }
}
