/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 22.11.2026
 * Description: Stores passenger attributes (ID, name, flight number, ticket class, boarding group).
 */

public class Passenger {

    private int passengerId;
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;

    // This is for to define our passenger informations
    public Passenger (int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber= flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // This is for to get Passenger ID (unique passenger identifier)
    public int getPassengerId(){
        return passengerId;
    }

    // This is for to get Name (passenger's full name)
    public String getName(){
        return name;
    }

    // This is for to get Flight Number (flight assigned to the passenger)
    public String getFlightNumber(){
        return flightNumber;
    }

    // This is for to get Ticket Class (economy, business, first)
    public String getTicketClass(){
        return ticketClass;
    }

    // This is for to get Boarding Group (boarding group number)
    public int getBoardingGroup(){
        return boardingGroup;
    }

    @Override
    public String toString() {
        return "ID: " + passengerId + " | Name: " + name + " | Flight: " + flightNumber +
                " | Class: " + ticketClass + " | Group: " + boardingGroup;
    }

}