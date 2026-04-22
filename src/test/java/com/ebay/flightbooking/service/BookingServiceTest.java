package com.ebay.flightbooking.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ebay.flightbooking.dto.BookingResponse;
import com.ebay.flightbooking.dto.CreateBookingRequest;
import com.ebay.flightbooking.entity.Flight;
import com.ebay.flightbooking.exception.FlightNotFoundException;
import com.ebay.flightbooking.exception.NoSeatsAvailableException;
import com.ebay.flightbooking.repository.BookingRepository;
import com.ebay.flightbooking.repository.FlightRepository;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private FlightRepository flightRepository;

    @Mock
    private BookingRepository bookingRepository;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void bookSeatShouldCreateBookingWhenSeatsAreAvailable() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setFlightNumber("AI101");
        request.setPassengerName("Anusha");

        Flight flight = new Flight("AI101", 2, 0);
        when(flightRepository.findByFlightNumber("AI101")).thenReturn(Optional.of(flight));

        BookingResponse response = bookingService.bookSeat(request);

        assertNotNull(response.bookingId());
        assertEquals("AI101", response.flightNumber());
        assertEquals("Anusha", response.passengerName());
        assertEquals(1, response.seatNumber());
        assertNotNull(response.bookingTime());
        assertEquals("Seat booked successfully", response.message());
        assertEquals(1, flight.getBookedSeats());
        verify(bookingRepository).save(any());
    }

    @Test
    void bookSeatShouldThrowWhenFlightDoesNotExist() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setFlightNumber("UNKNOWN");
        request.setPassengerName("Anusha");

        when(flightRepository.findByFlightNumber("UNKNOWN")).thenReturn(Optional.empty());

        FlightNotFoundException exception = assertThrows(
                FlightNotFoundException.class,
                () -> bookingService.bookSeat(request)
        );

        assertEquals("Flight not found with number: UNKNOWN", exception.getMessage());
        verify(bookingRepository, never()).save(any());
    }

    @Test
    void bookSeatShouldThrowWhenNoSeatsAreAvailable() {
        CreateBookingRequest request = new CreateBookingRequest();
        request.setFlightNumber("UK303");
        request.setPassengerName("Anusha");

        Flight flight = new Flight("UK303", 1, 1);
        when(flightRepository.findByFlightNumber("UK303")).thenReturn(Optional.of(flight));

        NoSeatsAvailableException exception = assertThrows(
                NoSeatsAvailableException.class,
                () -> bookingService.bookSeat(request)
        );

        assertEquals("No seats available on flight: UK303", exception.getMessage());
        verify(bookingRepository, never()).save(any());
    }
}
