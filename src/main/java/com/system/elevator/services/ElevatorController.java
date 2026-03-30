package com.system.elevator.services;

import com.system.elevator.enums.Direction;
import com.system.elevator.enums.Status;
import com.system.elevator.models.Elevator;
import java.util.TreeSet;

public class ElevatorController {
    private Elevator elevator;

    public ElevatorController(Elevator elevator) {
        this.elevator = elevator;
    }

    public void addRequest(int floor, Direction direction) {
        if (direction == Direction.UP) {
            elevator.addUpRequest(floor);
        } else if (direction == Direction.DOWN) {
            elevator.addDownRequest(floor);
        }
        processRequests();
    }

    public void processRequests() {
        while (!elevator.getUpRequests().isEmpty() || !elevator.getDownRequests().isEmpty()) {
            if (elevator.getDirection() == Direction.UP || elevator.getDirection() == Direction.IDLE) {
                processUpRequests();
                processDownRequests();
            } else {
                processDownRequests();
                processUpRequests();
            }
        }
        elevator.setDirection(Direction.IDLE);
        System.out.println("Elevator " + elevator.getId() + " is now IDLE at floor " + elevator.getCurrentFloor());
    }

    private void processUpRequests() {
        TreeSet<Integer> upRequests = elevator.getUpRequests();
        while (!upRequests.isEmpty()) {
            Integer nextFloor = upRequests.ceiling(elevator.getCurrentFloor());
            if (nextFloor == null) {
                // Check if there's any request below us that we missed or wait
                nextFloor = upRequests.first();
            }
            moveToFloor(nextFloor, Direction.UP);
            upRequests.remove(nextFloor);
        }
    }

    private void processDownRequests() {
        TreeSet<Integer> downRequests = elevator.getDownRequests();
        while (!downRequests.isEmpty()) {
            Integer nextFloor = downRequests.floor(elevator.getCurrentFloor());
            if (nextFloor == null) {
                nextFloor = downRequests.last();
            }
            moveToFloor(nextFloor, Direction.DOWN);
            downRequests.remove(nextFloor);
        }
    }

    private void moveToFloor(int targetFloor, Direction direction) {
        elevator.setDirection(direction);
        int currentFloor = elevator.getCurrentFloor();
        
        while (currentFloor != targetFloor) {
            if (currentFloor < targetFloor) currentFloor++;
            else currentFloor--;
            
            elevator.setCurrentFloor(currentFloor);
            System.out.println("Elevator " + elevator.getId() + " moving to Floor " + currentFloor);
        }
        
        openDoors();
        closeDoors();
    }

    private void openDoors() {
        elevator.setStatus(Status.OPEN);
        System.out.println("Elevator " + elevator.getId() + " Doors OPEN at floor " + elevator.getCurrentFloor());
    }

    private void closeDoors() {
        elevator.setStatus(Status.CLOSED);
        System.out.println("Elevator " + elevator.getId() + " Doors CLOSED.");
    }
}
