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
}