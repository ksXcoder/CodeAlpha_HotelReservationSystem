# CodeAlpha Hotel Reservation System

A console-based Java hotel room booking application.

## Features
- View all rooms and room categories (Standard, Deluxe, Suite).
- View available rooms.
- Book an available room.
- Calculate total price based on nights.
- Simulate payment confirmation.
- Cancel a booking using its booking ID.
- View booking details.
- Save bookings in `bookings.txt` so they remain available after restarting.

## Requirements
- JDK 8 or later
- VS Code (or any Java IDE)

## Run
Open a terminal in this folder and run:

```bash
javac HotelReservationSystem.java
java HotelReservationSystem
```

The program starts with six sample rooms. Booking records are stored in `bookings.txt` in the current working directory.

## Test checklist
1. View all rooms and available rooms.
2. Book an available room and confirm payment with Y.
3. Try booking the same room again; it should be rejected.
4. View bookings and note the booking ID.
5. Cancel that booking and confirm the room becomes available.
6. Exit and restart to confirm active bookings are saved.
