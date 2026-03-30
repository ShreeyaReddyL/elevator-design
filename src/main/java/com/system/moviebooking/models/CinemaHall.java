package com.system.moviebooking.models;

import java.util.List;

public class CinemaHall {
    private String id;
    private String name;
    private List<Seat> seats;

    public CinemaHall(String id, String name, List<Seat> seats) {
        this.id = id;
        this.name = name;
        this.seats = seats;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<Seat> getSeats() { return seats; }
}
