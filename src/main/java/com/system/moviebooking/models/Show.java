package com.system.moviebooking.models;

import com.system.moviebooking.enums.SeatStatus;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.HashMap;

public class Show {
    private String id;
    private Movie movie;
    private CinemaHall hall;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Map<String, SeatStatus> seatStatusMap;

    public Show(String id, Movie movie, CinemaHall hall, LocalDateTime startTime, int durationInMins) {
        this.id = id;
        this.movie = movie;
        this.hall = hall;
        this.startTime = startTime;
        this.endTime = startTime.plusMinutes(durationInMins);
        this.seatStatusMap = new HashMap<>();
        initializeSeatStatus();
    }

    private void initializeSeatStatus() {
        for (Seat seat : hall.getSeats()) {
            seatStatusMap.put(seat.getId(), SeatStatus.AVAILABLE);
        }
    }

    public String getId() { return id; }
    public Movie getMovie() { return movie; }
    public CinemaHall getHall() { return hall; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public Map<String, SeatStatus> getSeatStatusMap() { return seatStatusMap; }

    public synchronized void reserveSeat(String seatId) {
        if (seatStatusMap.get(seatId) == SeatStatus.AVAILABLE) {
            seatStatusMap.put(seatId, SeatStatus.RESERVED);
        } else {
            throw new RuntimeException("Seat " + seatId + " is not available correctly.");
        }
    }

    public synchronized void bookSeat(String seatId) {
        seatStatusMap.put(seatId, SeatStatus.BOOKED);
    }

    public synchronized void releaseSeat(String seatId) {
        seatStatusMap.put(seatId, SeatStatus.AVAILABLE);
    }
}
