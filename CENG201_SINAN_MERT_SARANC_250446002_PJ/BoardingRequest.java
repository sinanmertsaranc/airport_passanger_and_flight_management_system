/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 26.11.2026
 */

public class BoardingRequest{

    private long requestTime;
    private int passengerId;
    private String flightNumber;

    // This is for to define our passenger informations
    public BoardingRequest (int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // These are for to get passenger id, flight number, request time.
    public int getPassengerId(){return passengerId;}

    public String getFlightNumber(){return flightNumber;}

    public long getRequestTime(){return requestTime;}

    @Override
    public String toString() {
        return "BoardingRequest [Passenger ID= " + passengerId + ", Flight =" + flightNumber + ", Request Time= " + requestTime + "]";
    }
}