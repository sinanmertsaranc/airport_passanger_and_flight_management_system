/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 02.12.2026
 */

public class BoardingRecord{

    private long requestTime;
    private int passengerId;
    private String flightNumber;

    // This is for to define our passenger informations
    public BoardingRecord(int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // This is for to get passenger id, flight number, request time
    public long getRequestTime(){return requestTime;}

    public int getPassengerId(){return passengerId;}

    public String getFlightNumber(){return flightNumber;}


    @Override
    public String toString() {
        return "BoardingRecord [Passenger ID= " + passengerId + ", Flight =" + flightNumber + ", Request Time= " + requestTime + "]";
    }
}