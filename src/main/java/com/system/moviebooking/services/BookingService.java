package com.system.moviebooking.services;

import com.system.moviebooking.models.*;
import com.system.moviebooking.enums.*;
import java.util.*;

public class BookingService {
    private Map<String, Booking> bookings = new HashMap<>();

    public Booking createBooking(User user, Show show, List<Seat> requestedSeats) {
        // Step 1: Check availability and reserve seats
        synchronized (show) {
            for (Seat seat : requestedSeats) {
                if (show.getSeatStatusMap().get(seat.getId()) != SeatStatus.AVAILABLE) {
                    throw new RuntimeException("One or more selected seats are not available.");
                }
            }
            
            for (Seat seat : requestedSeats) {
                show.reserveSeat(seat.getId());
            }
        }

        // Step 2: Create a booking record
        double amount = calculateAmount(requestedSeats);
        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, show, requestedSeats, user, amount);
        bookings.put(bookingId, booking);
        
        return booking;
    }

    public synchronized void confirmBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) return;

        // Mark seats as booked
        Show show = booking.getShow();
        for (Seat seat : booking.getSeats()) {
            show.bookSeat(seat.getId());
        }
        booking.setStatus(BookingStatus.SUCCESSFUL);
        System.out.println("Booking " + bookingId + " confirmed for user: " + booking.getUser().getName());
    }

    public synchronized void failBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) return;

        // Release reserved seats
        Show show = booking.getShow();
        for (Seat seat : booking.getSeats()) {
            show.releaseSeat(seat.getId());
        }
        booking.setStatus(BookingStatus.FAILED);
        System.out.println("Booking " + bookingId + " failed.");
    }

    private double calculateAmount(List<Seat> seats) {
        double total = 0;
        for (Seat seat : seats) {
            total += (seat.getType() == SeatType.PREMIUM ? 300 : 150);
        }
        return total;
    }
}
