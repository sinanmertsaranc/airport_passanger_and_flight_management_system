/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 22.11.2026
 */

public class Passenger {

    private int passengerId;
    private String name;
    private String flightNumber;
    private String ticketClass;
    private int boardingGroup;

    // This is for to define our passenger informations
    public Passenger (int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup){
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    //These are for to get passenger id, name, flight number, ticket class, boarding group.
    public int getPassengerId(){return passengerId;}

    public String getName() {return name;}

    public String getFlightNumber() {return flightNumber;}

    public String getTicketClass() {return ticketClass;}

    public int getBoardingGroup() {return boardingGroup;}

    @Override
    public String toString() {
        return "ID: " + passengerId + " | Name: " + name + " | Flight: " + flightNumber +
                " | Class: " + ticketClass + " | Group: " + boardingGroup;
    }
}