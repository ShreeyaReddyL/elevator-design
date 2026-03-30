package com.system.elevator;

import com.system.elevator.enums.Direction;
import com.system.elevator.services.ElevatorSystem;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing Elevator System with 2 Elevators...");
        ElevatorSystem system = new ElevatorSystem(2);

        System.out.println("\nRequest: Floor 5, UP");
        system.handleExternalRequest(5, Direction.UP);

        System.out.println("\nRequest: Floor 3, UP (User on Floor 3 wants to go up)");
        system.handleExternalRequest(3, Direction.UP);

        System.out.println("\nRequest: Floor 1, DOWN (Elevator at 5 is finished, then goes to 1)");
        system.handleExternalRequest(1, Direction.DOWN);

        System.out.println("\n--- End of Simulation ---");
    }
}
