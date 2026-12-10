/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 */

public class Main {

    public static void main(String[] args){
        System.out.println(" Task 1 - Test Scenario ");
        testTask1();
        System.out.println(" \n Task 2 - Test Scenario ");
        testTask2();
        System.out.println(" \n Task 3 - Test Scenario ");
        testTask3();
        System.out.println(" \n Task 4 - Test Scenario ");
        testTask4();
    }

     //* Date: 24.11.2026
    public static void testTask1(){
        PassengerList passengerList = new PassengerList();

        // Add 5 passengers
        passengerList.addPassenger(new Passenger(4848, "Sinan Mert Saranç", "VF607", "Business" , 1));
        passengerList.addPassenger(new Passenger(6868, "Zeynep Aslan", "VF607", "Business" , 2));
        passengerList.addPassenger(new Passenger(6006, "Bora Kara", "TK0648", "First" , 8));
        passengerList.addPassenger(new Passenger(1869, "Aslı Kurt", "TK5482", "Economy" , 5));
        passengerList.addPassenger(new Passenger(4650, "Hasan Hüseyin Malta", "TK5618", "Economy" , 11));
        System.out.println("\n5 passenger added.");

        // Remove passenger with id
        System.out.println("\n1 passenger removed. (ID = 1869)");
        passengerList.removePassenger(1869);

        //Search passenger with id
        System.out.println("\n1 passenger searching. (ID 1020)");
        Passenger foundPassenger = passengerList.findPassenger(1020);
        if (foundPassenger != null) {
            System.out.println("Passenger found: " + foundPassenger);
        } else {
            System.out.println("Passenger not found.");
        }

        //Print passenger list
        System.out.print("\nFinal ");
        passengerList.printList();

    }

    //* Date: 28.11.2026
    public static void testTask2(){
        BoardingQueue boardingQueue = new BoardingQueue();

        // Add 8 boarding requests
        boardingQueue.enqueue(new BoardingRequest(4848, "VF607", 1001L));
        boardingQueue.enqueue(new BoardingRequest(6868, "VF607", 1002L));
        boardingQueue.enqueue(new BoardingRequest(6006, "TK0648", 1003L));
        boardingQueue.enqueue(new BoardingRequest(1869, "TK5482", 1004L));
        boardingQueue.enqueue(new BoardingRequest(4650, "TK5618", 1005L));
        boardingQueue.enqueue(new BoardingRequest(1026, "TK1938", 1006L));
        boardingQueue.enqueue(new BoardingRequest(1507, "TK1881", 1007L));
        boardingQueue.enqueue(new BoardingRequest(9108, "TK2551", 1008L));

        System.out.println("\n" + boardingQueue.size() + " boarding requests added.");

        // Process (dequeue) 3 passengers
        System.out.println("\n3 boarding requests processed:");
        System.out.println("Processed: " + boardingQueue.dequeue());
        System.out.println("Processed: " + boardingQueue.dequeue());
        System.out.println("Processed: " + boardingQueue.dequeue());

        // Print the remaining queue
        System.out.print("\n");
        boardingQueue.printQueue();

    }

    //* Date: 5.12.2026
    public static void testTask3(){

        BoardingStack boardingStack = new BoardingStack();

        // Add 5 boarding records
        boardingStack.push(new BoardingRecord(4848, "TK1938", 2001L));
        boardingStack.push(new BoardingRecord(6006, "TK1881", 2002L));
        boardingStack.push(new BoardingRecord(6868, "TK1923", 2003L));
        boardingStack.push(new BoardingRecord(1645, "TK2005", 2004L));
        boardingStack.push(new BoardingRecord(1642, "TK2026", 2005L));

        System.out.println("\n5 boarding records added.");

        // Process (pop) 2 records
        System.out.println("\nProcessing 2 boarding records:");
        System.out.println("Popped: " + boardingStack.pop());
        System.out.println("Popped: " + boardingStack.pop());


        // Print the remaining stack
        System.out.print("\n");
        boardingStack.printStack();
    }

    //* Date: 8.12.2026
    public static void testTask4(){

        AirportSystem system = new AirportSystem();

        // Add 10 passengers.
        system.addPassenger(new Passenger(4848, "Sinan Mert Saranç", "VF607", "Business" , 1));
        system.addPassenger(new Passenger(6868, "Zeynep Aslan", "VF607", "Business" , 2));
        system.addPassenger(new Passenger(6006, "Bora Kara", "TK0648", "First" , 8));
        system.addPassenger(new Passenger(1869, "Aslı Kurt", "TK5482", "Economy" , 5));
        system.addPassenger(new Passenger(4650, "Hasan Hüseyin Malta", "TK5618", "Economy" , 11));
        system.addPassenger(new Passenger(4987, "Kadir Aslan", "TK6806", "First", 2));
        system.addPassenger(new Passenger(3216, "Hamza Yılmaz", "TK1712", "Economy", 4));
        system.addPassenger(new Passenger(1209, "Ferhunde Kaplan", "VF803", "Economy", 18));
        system.addPassenger(new Passenger(2711, "Rukiye Beyoğlu", "VF501", "First", 2));
        system.addPassenger(new Passenger(2004, "Ali Rıza Tekin", "TK3002", "Economy", 38));

        System.out.println("\n10 passenger added.");
        System.out.print("\n");

        // Add 5 boarding requests.
        system.addBoardingRequest(new BoardingRequest(4848, "VF607", 1001L));
        system.addBoardingRequest(new BoardingRequest(6868, "VF607", 1002L));
        system.addBoardingRequest(new BoardingRequest(6006, "TK0648", 1003L));
        system.addBoardingRequest(new BoardingRequest(1869, "TK5482", 1004L));
        system.addBoardingRequest(new BoardingRequest(4650, "TK5618", 1005L));

        System.out.println("5 boarding request added.");
        System.out.print("\n");

        // Add 2 boarding records.
        system.addBoardingRecord(new BoardingRecord(4848, "TK1938", 2001L));
        system.addBoardingRecord(new BoardingRecord(6868, "TK1881", 2002L));

        System.out.println("2 boarding record added.");
        System.out.print("\n");

        // Process 4 boarding requests.
        System.out.println("4 boarding requests processed:");
        System.out.println("Processed: " + system.processBoardingRequest());
        System.out.println("Processed: " + system.processBoardingRequest());
        System.out.println("Processed: " + system.processBoardingRequest());
        System.out.println("Processed: " + system.processBoardingRequest());

        // Print final system state
        System.out.print("\n");
        system.printAllSystem();

        // Sort and print passengers by ticketClass.
        system.sortAndPrintPassengersByTicketClass();

    }
}