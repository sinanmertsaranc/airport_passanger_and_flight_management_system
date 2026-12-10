# Airport Passenger and Flight Management System

A Java console application built from scratch for the **CENG 201 (Data Structures and Algorithms)** course project. All required data structures (Singly Linked List, Queue, Stack) and the sorting algorithm (Bubble Sort) are implemented without using Java's built-in collection classes.

## Project Structure

- `Passenger.java` - Stores passenger details (`passengerId`, `name`, `flightNumber`, `ticketClass`, `boardingGroup`).
- `PassengerList.java` - Custom Singly Linked List for managing registered passengers (`addPassenger`, `removePassenger`, `findPassenger`, `printList`).
- `BoardingRequest.java` - Stores boarding queue request data (`passengerId`, `flightNumber`, `requestTime`).
- `BoardingQueue.java` - Custom FIFO Queue implemented with a Linked List (`enqueue`, `dequeue`, `size`, `printQueue`).
- `BoardingRecord.java` - Stores completed boarding log entries (`passengerId`, `flightNumber`, `requestTime`).
- `BoardingStack.java` - Custom LIFO Stack implemented with a Linked List (`push`, `pop`, `peek`, `printStack`).
- `AirportSystem.java` - Integrates the Linked List, Queue, and Stack, processes boarding requests, and sorts passengers by ticket class priority (`First`, `Business`, `Economy`) using Bubble Sort.
- `Main.java` - Runs the test scenarios for Tasks 1 through 4.
- `Airport_Management_System_Report.pdf` - Contains Big O time complexity analyses, console outputs, and GitHub contribution logs.

## Implemented Tasks

1. **Task 1 - Passenger List (Linked List):** Supports adding, removing by ID, searching by ID, and printing registered flight passengers.
2. **Task 2 - Boarding Queue (FIFO):** Processes boarding requests in arrival order using `front` and `rear` pointers in $O(1)$ time.
3. **Task 3 - Boarding Record Stack (LIFO):** Tracks recent boarding actions so the latest records can be accessed or undone in $O(1)$ time.
4. **Task 4 - Integrated System & Sorting:** Connects all structures in `AirportSystem` and orders passengers by class priority (`First` -> `Business` -> `Economy`) with stable Bubble Sort.

## How to Compile and Run

Open a terminal inside the project directory and run:

```bash
javac *.java
java Main
```

## Author

- **Sinan Mert Saranç** (250446002) - Software Engineering, University of Turkish Aeronautical Association (UTAA)
