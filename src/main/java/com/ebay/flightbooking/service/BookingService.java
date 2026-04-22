package com.ebay.flightbooking.service;

import org.springframework.stereotype.Service;

import com.ebay.flightbooking.dto.BookingResponse;
import com.ebay.flightbooking.dto.CreateBookingRequest;
import com.ebay.flightbooking.entity.Booking;
import com.ebay.flightbooking.entity.Flight;
import com.ebay.flightbooking.exception.FlightNotFoundException;
import com.ebay.flightbooking.exception.NoSeatsAvailableException;
import com.ebay.flightbooking.repository.BookingRepository;
import com.ebay.flightbooking.repository.FlightRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BookingService {
    private final FlightRepository flightRepository;
    private final BookingRepository bookingRepository;

    public BookingService(FlightRepository flightRepository, BookingRepository bookingRepository) {
        this.flightRepository = flightRepository;
        this.bookingRepository = bookingRepository;
    }

    public BookingResponse bookSeat(CreateBookingRequest request) {
        log.info("Booking request received for flightNumber={}, passengerName={}",
                request.getFlightNumber(), request.getPassengerName());

        Flight flight = flightRepository.findByFlightNumber(request.getFlightNumber())
                .orElseThrow(() -> new FlightNotFoundException(request.getFlightNumber()));

        int seatNumber;
        synchronized (flight) {
            if (!flight.hasAvailableSeats()) {
                log.warn("No seats available for flightNumber={}", request.getFlightNumber());
                throw new NoSeatsAvailableException(request.getFlightNumber());
            }

            flight.setBookedSeats(flight.getBookedSeats() + 1);
            seatNumber = flight.getBookedSeats();
            log.info("Seat assigned for flightNumber={}, seatNumber={}, bookedSeats={}",
                    request.getFlightNumber(), seatNumber, flight.getBookedSeats());
        }

        Booking booking = new Booking(
                request.getFlightNumber(),
                request.getPassengerName(),
                seatNumber
        );
        bookingRepository.save(booking);
        log.info("Booking created with bookingId={} for flightNumber={}",
                booking.getBookingId(), booking.getFlightNumber());
        return new BookingResponse(
                booking.getBookingId(),
                booking.getFlightNumber(),
                booking.getPassengerName(),
                booking.getSeatNumber(),
                booking.getBookingTime(),
                "Seat booked successfully"
        );
    }
}
