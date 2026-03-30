package com.system.elevator.services;

import com.system.elevator.models.Elevator;
import com.system.elevator.enums.Direction;
import java.util.ArrayList;
import java.util.List;

public class ElevatorSystem {
    private List<ElevatorController> controllers;

    public ElevatorSystem(int numElevators) {
        controllers = new ArrayList<>();
        for (int i = 1; i <= numElevators; i++) {
            Elevator elevator = new Elevator(i);
            controllers.add(new ElevatorController(elevator));
        }
    }

    public void handleExternalRequest(int floor, Direction direction) {
        // Simple dispatch logic: pick the first elevator for now or an idle one
        ElevatorController bestController = controllers.get(0);
        bestController.addRequest(floor, direction);
    }

    public void handleInternalRequest(int elevatorId, int targetFloor) {
        for (ElevatorController controller : controllers) {
            // Check elevator id... for now simplistically
            // controller.addRequest(targetFloor, ...);
        }
    }
}
