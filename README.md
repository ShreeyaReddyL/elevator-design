# Elevator System (LLD)

This project provides a robust Low-Level Design (LLD) and implementation for a multi-story Elevator System.

## Features
- **Intelligent Dispatching**: Managed by an `ElevatorSystem` with individual `ElevatorController` instances.
- **Priority Management**: Uses a SCAN-like algorithm (Elevator algorithm) with `TreeSet` to manage up and down requests efficiently.
- **Support for Multi-floor & Multi-car**: Scalable to any number of elevators and floors.
- **State Management**: Tracks current floor, direction (UP/DOWN/IDLE), and door statuses (OPEN/CLOSED).

## Class Diagram

```mermaid
classDiagram
    direction TB
    class Request {
        -int sourceFloor
        -int destinationFloor
        -Direction direction
    }
    class Elevator {
        -int id
        -int currentFloor
        -Direction direction
        -Status status
        -TreeSet~Integer~ upRequests
        -TreeSet~Integer~ downRequests
        +addUpRequest(int floor)
        +addDownRequest(int floor)
    }
    class ElevatorController {
        -Elevator elevator
        +addRequest(int floor, Direction direction)
        +processRequests()
        -moveToFloor(int targetFloor, Direction direction)
    }
    class ElevatorSystem {
        -List~ElevatorController~ controllers
        +handleExternalRequest(int floor, Direction direction)
        +handleInternalRequest(int elevatorId, int targetFloor)
    }

    ElevatorSystem "1" *-- "many" ElevatorController
    ElevatorController "1" o-- "1" Elevator
    Request ..> ElevatorSystem : External Request
```

## How to Run
1. Ensure JDK is installed.
2. Compile:
   ```powershell
   javac -d out src/main/java/com/system/elevator/enums/*.java src/main/java/com/system/elevator/models/*.java src/main/java/com/system/elevator/services/*.java src/main/java/com/system/elevator/*.java
   ```
3. Execute Simulation:
   ```powershell
   java -cp out com.system.elevator.Main
   ```

## Folder Structure
```text
src/main/java/com/system/elevator/
├── enums/            # Direction, Status
├── models/           # Elevator, Request
├── services/         # ElevatorSystem, ElevatorController
└── Main.java         # Simulation Entry Point
```

## Design Rationale
- **Efficiency**: The use of `upRequests` and `downRequests` (TreeSets) ensures that the elevator hits intermediate stops along its path, reducing wait times.
- **Modularity**: Controllers and the central dispatcher (System) are independent, allowing for polymorphic dispatcher patterns (e.g., Nearest First, Zoning, etc.).
