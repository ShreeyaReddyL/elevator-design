package com.system.elevator.models;

import com.system.elevator.enums.Direction;
import com.system.elevator.enums.Status;
import java.util.TreeSet;

public class Elevator {
    private int id;
    private int currentFloor;
    private Direction direction;
    private Status status;
    private TreeSet<Integer> upRequests;
    private TreeSet<Integer> downRequests;

    public Elevator(int id) {
        this.id = id;
        this.currentFloor = 0;
        this.direction = Direction.IDLE;
        this.status = Status.CLOSED;
        this.upRequests = new TreeSet<>();
        this.downRequests = new TreeSet<>();
    }

    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public void setCurrentFloor(int currentFloor) { this.currentFloor = currentFloor; }
    public Direction getDirection() { return direction; }
    public void setDirection(Direction direction) { this.direction = direction; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public TreeSet<Integer> getUpRequests() { return upRequests; }
    public TreeSet<Integer> getDownRequests() { return downRequests; }

    public void addUpRequest(int floor) { upRequests.add(floor); }
    public void addDownRequest(int floor) { downRequests.add(floor); }
}
