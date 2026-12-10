/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 07.12.2026
 */

public class AirportSystem {

    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;

    private Passenger[] listedPassengers;
    private int totalPassengersCount;

    public AirportSystem() {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
        this.listedPassengers = new Passenger[100];
        this.totalPassengersCount = 0;
    }

    // Add a passenger to passenger list
    public void addPassenger(Passenger passenger) {
        if (passenger == null){
            return;
        }
        passengerList.addPassenger(passenger);
        if (totalPassengersCount >= listedPassengers.length) {
            System.out.println("Passenger's list is full");
            return;
        }
        listedPassengers[totalPassengersCount] = passenger;
        totalPassengersCount += 1;
    }

    // For add a new request in the queue
    public void addBoardingRequest(BoardingRequest request){boardingQueue.enqueue(request);}

    // For add a new record in the stack
    public void addBoardingRecord(BoardingRecord record){boardingStack.push(record);}

    // For process a boarding request
    public BoardingRequest processBoardingRequest() {
        BoardingRequest currentRequest = boardingQueue.dequeue();
        if (currentRequest == null) {
            return null;
        }
        boardingStack.push(new BoardingRecord(currentRequest.getPassengerId(), currentRequest.getFlightNumber(), currentRequest.getRequestTime()));
        return currentRequest;
    }

    // Prints the passenger list, boarding queue, boarding stack or all together
    public void printLinkedList(){passengerList.printList();}

    public void printQueue(){boardingQueue.printQueue();}

    public void printStack(){boardingStack.printStack();}

    public void printAllSystem(){
        System.out.println("Final system state printing...");
        printLinkedList();
        printQueue();
        printStack();
    }

    // To determine rank for ticket classes
    private int getTicketClass(String ticketClass) {
        return switch (ticketClass.toLowerCase()) {
            case "first" -> 1;
            case "business" -> 2;
            case "economy" -> 3;
            default -> 4;
        };
    }

    // For organize and print passengers by ticket class (Bubble Sort)
    public void sortAndPrintPassengersByTicketClass() {

        Passenger[] sorted = new Passenger[totalPassengersCount];
        for (int i = 0; i< totalPassengersCount; i++) {
            sorted[i] = listedPassengers[i];
        }
        int lengthList = sorted.length;
        Passenger temp = null;

        for (int i = 0; i < lengthList; i++) {
            for (int j = 1; j < lengthList - i; j++) {
                int firstPassenger = getTicketClass(sorted[j-1].getTicketClass());
                int secondPassenger = getTicketClass(sorted[j].getTicketClass());
                if (firstPassenger > secondPassenger) {
                    temp = sorted[j - 1];
                    sorted[j-1] =sorted[j];
                    sorted[j] = temp;
                }
            }
        }
        System.out.print("Passengers Sorted by Ticket Class (First, Business, Economy)\n");
        for (int i = 0; i < totalPassengersCount; i++) {
            System.out.println(sorted[i]);
        }
    }
}