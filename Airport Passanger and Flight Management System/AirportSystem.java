/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 07.12.2026
 * Description: Integrates PassengerList, BoardingQueue, BoardingStack, and ticket class sorting.
 */

public class AirportSystem {

    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    // Tracks registered passengers locally so PassengerList remains untouched
    private Passenger[] registeredPassengers;
    private int passengerCount;

    // Constructor to initialize all sub-systems
    public AirportSystem() {
        this.passengerList =new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
        this.registeredPassengers = new Passenger[100];
        this.passengerCount = 0;
    }

    //Add a passenger to the system
    public void addPassenger(Passenger passenger) {
        passengerList.addPassenger(passenger);
        if (passengerCount <registeredPassengers.length) {
            registeredPassengers[passengerCount++] = passenger;
        }
    }

    // Add a boarding request to the queue
    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }

    // Add a boarding record to the stack
    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    // Process a boarding request
    public void processBoardingRequest() {
        BoardingRequest processed = boardingQueue.dequeue();
        if (processed != null) {
            System.out.println("Processed Boarding Request: " + processed);
            BoardingRecord record = new BoardingRecord(
                    processed.getPassengerId(),
                    processed.getFlightNumber(),
                    processed.getRequestTime()
            );
            boardingStack.push(record);
        }
    }

    // Print the current system state
    public void printLinkedList() {
        System.out.println("\n--- Registered Passengers (Linked List) ---");
        passengerList.printList();
    }

    public void printQueue() {
        System.out.println("\n--- Waiting Boarding Requests (Queue) ---");
        boardingQueue.printQueue();
    }

    public void printStack() {
        System.out.println("\n--- Completed/Dropped Boarding Records (Stack) ---");
        boardingStack.printStack();
    }

    // Helper method to assign priority rank to ticket classes (First -> Business -> Economy)
    private int getTicketClassPriority(String ticketClass) {
        if (ticketClass.equalsIgnoreCase("First")) {
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else {
            return 3; // Economy
        }
    }

    // Add a sorting algorithm such as Bubble Sort, Insertion Sort, or Merge Sort to organize passengers by ticketClass.
    public void sortAndPrintPassengersByTicketClass() {
        // Copy active passengers to avoid altering original insertion order
        Passenger[] sorted = new Passenger[passengerCount];
        for (int i = 0; i< passengerCount; i++) {
            sorted[i] = registeredPassengers[i];
        }

        for (int i = 0; i < passengerCount - 1; i++) {
            for (int j = 0; j < passengerCount - i - 1; j++) {
                int p1 = getTicketClassPriority(sorted[j].getTicketClass());
                int p2 = getTicketClassPriority(sorted[j + 1].getTicketClass());
                if (p1 > p2) {
                    Passenger temp =sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        System.out.println("\n--- Passengers Sorted by Ticket Class (First -> Business -> Economy) ---");
        for (int i = 0; i < passengerCount; i++) {
            System.out.println(sorted[i]);
        }
    }
}