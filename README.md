# Movie Ticket Booking System (LLD)

This is a comprehensive Low-Level Design (LLD) and implementation of a Movie Ticket Booking System in Java.

## Features
- **Modern Design**: Built with clean code practices, separation of concerns, and robust concurrency handling.
- **Search**: Support for searching movies and shows (simulated).
- **Booking**: Multi-seat booking functionality.
- **Concurrency**: Thread-safe seat reservation using `synchronized` blocks for show objects to prevent double-booking.
- **Models**: Realistic entities for Movie, Theater, CinemaHall, Show, User, and Booking.

## Class Diagram

```mermaid
classDiagram
    direction TB
    class Movie {
        -String id
        -String title
        -String description
        -int durationInMins
        -String language
        -Genre genre
    }
    class Theater {
        -String id
        -String name
        -Address address
        -List~CinemaHall~ halls
    }
    class CinemaHall {
        -String id
        -String name
        -List~Seat~ seats
    }
    class Seat {
        -String id
        -int row
        -int col
        -SeatType type
    }
    class Show {
        -String id
        -Movie movie
        -CinemaHall hall
        -LocalDateTime startTime
        -LocalDateTime endTime
        -Map~String, SeatStatus~ seatStatusMap
        +reserveSeat(String seatId)
        +bookSeat(String seatId)
        +releaseSeat(String seatId)
    }
    class Booking {
        -String id
        -Show show
        -List~Seat~ seats
        -User user
        -BookingStatus status
        -double amount
    }
    class User {
        -String id
        -String name
        -String email
    }

    Theater "1" *-- "many" CinemaHall
    CinemaHall "1" *-- "many" Seat
    Show "1" --> "1" Movie
    Show "1" --> "1" CinemaHall
    Booking "1" --> "1" Show
    Booking "1" --> "many" Seat
    Booking "1" --> "1" User
```

## How to Run
1. Ensure you have Java (JDK) installed.
2. Compile the project:
   ```powershell
   javac -d out src/main/java/com/system/moviebooking/enums/*.java src/main/java/com/system/moviebooking/models/*.java src/main/java/com/system/moviebooking/services/*.java src/main/java/com/system/moviebooking/*.java
   ```
3. Run the simulation:
   ```powershell
   java -cp out com.system.moviebooking.Main
   ```

## Folder Structure
```text
src/main/java/com/system/moviebooking/
├── enums/            # SeatStatus, SeatType, Genre, BookingStatus
├── models/           # Movie, Theater, Show, Seat, Booking, etc.
├── services/         # BookingService, SearchService
└── Main.java         # Simulation and Main Entry Point
```

## Design Rationale
- **Concurrency**: Double-booking is the most critical challenge in LLD. I used `synchronized` blocks on the `Show` object in `BookingService` to ensure that seat status checks and reservations are atomic for a specific show.
- **Extensibility**: The system can be easily extended to add more seat types (e.g., recliner), different payment methods, and dynamic pricing based on movie popularity or show timing.
