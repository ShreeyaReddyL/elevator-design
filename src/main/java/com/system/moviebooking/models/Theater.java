package com.system.moviebooking.models;

import java.util.List;

public class Theater {
    private String id;
    private String name;
    private Address address;
    private List<CinemaHall> halls;

    public Theater(String id, String name, Address address, List<CinemaHall> halls) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.halls = halls;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Address getAddress() { return address; }
    public List<CinemaHall> getHalls() { return halls; }
}
