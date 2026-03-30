package com.system.moviebooking.models;

import com.system.moviebooking.enums.BookingStatus;
import java.util.List;

public class Booking {
    private String id;
    private Show show;
    private List<Seat> seats;
    private User user;
    private BookingStatus status;
    private double amount;

    public Booking(String id, Show show, List<Seat> seats, User user, double amount) {
        this.id = id;
        this.show = show;
        this.seats = seats;
        this.user = user;
        this.amount = amount;
        this.status = BookingStatus.PENDING;
    }

    public String getId() { return id; }
    public Show getShow() { return show; }
    public List<Seat> getSeats() { return seats; }
    public User getUser() { return user; }
    public BookingStatus getStatus() { return status; }
    public void setStatus(BookingStatus status) { this.status = status; }
    public double getAmount() { return amount; }
}
