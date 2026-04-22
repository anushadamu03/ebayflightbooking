# Flight Booking

Simple Spring Boot REST API for booking seats on predefined flights. The project uses in-memory repositories, request validation, centralized exception handling, and a small unit test suite for the booking service.

## Stack

- Java 21
- Spring Boot 3.5.13
- Maven Wrapper
- Lombok
- JUnit 5 / Mockito

## Features

- Create a booking with `POST /api/bookings`
- Prevent overbooking with a synchronized seat allocation block
- Validate required request fields
- Return consistent error responses
- Seed sample flights at application startup

## Project Structure

- `controller`: REST endpoint and exception handler
- `service`: booking workflow
- `repository`: in-memory `ConcurrentHashMap` stores
- `entity`: internal domain models
- `dto`: request, response, and error payloads
- `config`: startup data seeding

## Seed Data

The application loads these flights on startup:

- `AI101` with `2` total seats
- `6E202` with `150` total seats
- `UK303` with `1` total seat



## Run The App

```bash
./mvnw spring-boot:run
```

The API will start on `http://localhost:8080`.

## API

### Create Booking

`POST /api/bookings`

Request body:

```json
{
  "flightNumber": "AI101",
  "passengerName": "Anusha"
}
```

Success response: `201 Created`

```json
{
  "bookingId": "b6f3f7ab-2f01-4dd7-b3d1-4f7b0abedb2a",
  "flightNumber": "AI101",
  "passengerName": "Anusha",
  "seatNumber": 1,
  "bookingTime": "2026-04-21T21:43:16.745",
  "message": "Seat booked successfully"
}
```

Validation error: `400 Bad Request`

```json
{
  "status": 400,
  "error": "Validation Failed",
  "message": "Flight number is required",
  "timestamp": "2026-04-21T21:43:16.745"
}
```

Flight not found: `404 Not Found`

```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Flight not found with number: XX999",
  "timestamp": "2026-04-21T21:43:16.745"
}
```

No seats available: `422 Unprocessable Entity`

```json
{
  "status": 422,
  "error": "No Seats Available",
  "message": "No seats available on flight: UK303",
  "timestamp": "2026-04-21T21:43:16.745"
}
```

## Test The API With curl

Create a booking:

```bash
curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"AI101","passengerName":"Anusha"}'
```

Trigger validation failure:

```bash
curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"","passengerName":""}'
```

Trigger flight not found:

```bash
curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"XX999","passengerName":"Anusha"}'
```

Trigger no seats available on the one-seat flight:

```bash
curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"UK303","passengerName":"First Passenger"}'

curl -X POST "http://localhost:8080/api/bookings" \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"UK303","passengerName":"Second Passenger"}'
```

## Run Tests

Run all tests:

```bash
./mvnw test
```