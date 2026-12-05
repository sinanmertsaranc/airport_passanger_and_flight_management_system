/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Description: Main class to run test scenarios for Tasks 1-4.
 */

public class Main {

    public static void main(String[] args){
        System.out.println(" Task 1 - Test Scenario ");
                testTask1();
        System.out.println(" \n Task 2 - Test Scenario ");
                testTask2();
        System.out.println(" \n Task 3 - Test Scenario ");
        testTask3();
    }

     //* Date: 24.11.2026
    public static void testTask1(){
        PassengerList passengerList = new PassengerList();

        // Add 5 passengers.
        passengerList.addPassenger(new Passenger(4848, "Sinan Mert Saranç", "VF607", "Business" , 1));
        passengerList.addPassenger(new Passenger(6868, "Zeynep Aslan", "VF607", "Business" , 2));
        passengerList.addPassenger(new Passenger(0606, "Bora Kara", "TK0648", "First" , 8));
        passengerList.addPassenger(new Passenger(1869, "Aslı Kurt", "TK5482", "Economy" , 5));
        passengerList.addPassenger(new Passenger(4650, "Hasan Hüseyin Malta", "TK5618", "Economy" , 11));

        // Remove one passenger by ID.
        System.out.println("\nRemoving passenger with ID 1869...");
        passengerList.removePassenger(1869);

        //Search for one passenger by ID.
        System.out.println("\nSearching for passenger with ID 1020...");
        Passenger foundPassenger = passengerList.findPassenger(1020);
        if (foundPassenger != null) {
            System.out.println("Passenger found: " + foundPassenger);
        } else {
            System.out.println("Passenger not found.");
        }

        //Print the final passenger list.
        System.out.print("\nFinal ");
        passengerList.printList();

    }

    //* Date: 28.11.2026
    public static void testTask2(){
        BoardingQueue boardingQueue = new BoardingQueue();

        // 1. Add 8 boarding requests
        boardingQueue.enqueue(new BoardingRequest(4848, "VF607", 1001L));
        boardingQueue.enqueue(new BoardingRequest(6868, "VF607", 1002L));
        boardingQueue.enqueue(new BoardingRequest(0606, "TK0648", 1003L));
        boardingQueue.enqueue(new BoardingRequest(1869, "TK5482", 1004L));
        boardingQueue.enqueue(new BoardingRequest(4650, "TK5618", 1005L));
        boardingQueue.enqueue(new BoardingRequest(1026, "TK1938", 1006L));
        boardingQueue.enqueue(new BoardingRequest(1507, "TK1881", 1007L));
        boardingQueue.enqueue(new BoardingRequest(9108, "TK2551", 1008L));

        System.out.println("\n" + boardingQueue.size() + " boarding requests added.");

        // 2. Process (dequeue) 3 passengers
        System.out.println("\n3 boarding requests processed:");
        System.out.println("Processed: " + boardingQueue.dequeue());
        System.out.println("Processed: " + boardingQueue.dequeue());
        System.out.println("Processed: " + boardingQueue.dequeue());

        // 3. Print the remaining queue
        System.out.println("\nRemaining queue");
        boardingQueue.printQueue();

    }

    //* Date: 5.12.2026
    public static void testTask3(){

        BoardingStack boardingStack = new BoardingStack();

        // 1. Add 5 boarding records
        boardingStack.push(new BoardingRecord(4848, "TK1938", 2001L));
        boardingStack.push(new BoardingRecord(0606, "TK1881", 2002L));
        boardingStack.push(new BoardingRecord(6868, "TK1923", 2003L));
        boardingStack.push(new BoardingRecord(0645, "TK2005", 2004L));
        boardingStack.push(new BoardingRecord(1642, "TK2026", 2005L));

        // 2. Process (pop) 2 records
        System.out.println("\nProcessing 2 boarding records:");
        System.out.println("Popped: " +boardingStack.pop());
        System.out.println("Popped: " + boardingStack.pop());


        // 3. Print the remaining stack
        System.out.println("\nRemaining stack:");
        boardingStack.printStack();
    }
}