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
        totalPassengersCount = totalPassengersCount + 1;
    }

    // Puts a new check-in or boarding request at the end of the waiting queue
    public void addBoardingRequest(BoardingRequest request){boardingQueue.enqueue(request);}

    // For add a drop record
    public void addBoardingRecord(BoardingRecord record){boardingStack.push(record);}

    // Process a boarding request
    public void processBoardingRequest() {
        BoardingRequest currentRequest = boardingQueue.dequeue();
        if (currentRequest == null) {
            return;
        }
        boardingStack.push(new BoardingRecord(currentRequest.getPassengerId(), currentRequest.getFlightNumber(), currentRequest.getRequestTime()));
    }

    // Print passenger list
    public void printLinkedList(){passengerList.printList();}
    // Print boarding queue
    public void printQueue(){boardingQueue.printQueue();}
    // Print boarding stack
    public void printStack(){boardingStack.printStack();}
    // Print all system
    public void printAllSystem(){
        printLinkedList();
        printQueue();
        printStack();
    }

    // To define rank for ticket classes (First, Business, Economy)
    private int getTicketClass(String ticketClass) {
        if (ticketClass.equalsIgnoreCase("First")) {return 1;}
        else if (ticketClass.equalsIgnoreCase("Business")) {return 2;}
        else {return 3;}
    }

    // For sort and print passengers by ticket class (Bubble Sort)
    public void sortAndPrintPassengersByTicketClass() {

        Passenger[] sorted = new Passenger[totalPassengersCount];
        for (int i = 0; i< totalPassengersCount; i++) {
            sorted[i] = listedPassengers[i];
        }

        for (int i = 0; i < totalPassengersCount - 1; i++) {
            for (int j = 0; j < totalPassengersCount - i - 1; j++) {
                int p1 = getTicketClass(sorted[j].getTicketClass());
                int p2 = getTicketClass(sorted[j + 1].getTicketClass());
                if (p1 > p2) {
                    Passenger temp =sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                }
            }
        }

        System.out.print("Passengers Sorted by Ticket Class (First, Business, Economy)\n");
        for (int i = 0; i < totalPassengersCount; i++) {
            System.out.println(sorted[i]);
        }
    }
}