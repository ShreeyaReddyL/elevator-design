package com.system.moviebooking;

import com.system.moviebooking.models.*;
import com.system.moviebooking.enums.*;
import com.system.moviebooking.services.*;
import java.time.LocalDateTime;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Step 1: Initialize some data
        Movie inception = new Movie("m1", "Inception", "A thief who enters dreams", 148, "English", Genre.SCI_FI);
        
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                seats.add(new Seat("s" + i + j, i, j, SeatType.REGULAR));
            }
        }
        
        CinemaHall hall1 = new CinemaHall("h1", "Hall 1", seats);
        Address address = new Address("Main St", "New York", "10001");
        Theater pvr = new Theater("t1", "PVR Cinemas", address, Arrays.asList(hall1));
        
        Show show1 = new Show("sh1", inception, hall1, LocalDateTime.now().plusHours(2), 148);
        
        SearchService searchService = new SearchService();
        searchService.addShow(show1);
        
        BookingService bookingService = new BookingService();
        
        User user1 = new User("u1", "Alice", "alice@example.com");
        User user2 = new User("u2", "Bob", "bob@example.com");
        
        // Step 2: Show available movies
        System.out.println("Searching for Inception shows...");
        List<Show> availableShows = searchService.searchShows("Inception", "New York");
        if (availableShows.isEmpty()) {
            System.out.println("No shows found.");
            return;
        }
        
        // Step 3: Book seats for user 1
        Show selectedShow = availableShows.get(0);
        List<Seat> selectedSeats1 = Arrays.asList(seats.get(0), seats.get(1));
        
        System.out.println("\nAlice is booking seats s11 and s12...");
        Booking booking1 = bookingService.createBooking(user1, selectedShow, selectedSeats1);
        bookingService.confirmBooking(booking1.getId());
        
        // Step 4: Bob tries to book same seats at the same time
        System.out.println("\nBob is attempting to book seat s11...");
        try {
            bookingService.createBooking(user2, selectedShow, Arrays.asList(seats.get(0)));
        } catch (RuntimeException e) {
            System.out.println("Bob's booking failed: " + e.getMessage());
        }
        
        // Step 5: Bob books another seat successfully
        System.out.println("\nBob is booking seat s13...");
        Booking booking2 = bookingService.createBooking(user2, selectedShow, Arrays.asList(seats.get(2)));
        bookingService.confirmBooking(booking2.getId());
        
        System.out.println("\n--- End of Simulation ---");
    }
}
