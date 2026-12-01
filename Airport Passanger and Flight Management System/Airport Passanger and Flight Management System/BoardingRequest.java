/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 26.11.2026
 * Description: Custom FIFO queue implementation to manage passenger boarding requests. (ID, flight number, request time).
 */

public class BoardingRequest {

    private int passengerId;
    private String flightNumber;
    private long requestTime;

    // This is for to define our passenger informations
    public BoardingRequest (int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    // This is for to get Passenger ID (ID of the passenger requesting registration.)
    public int getPassengerId(){
        return passengerId;
    }

    // This is for to get Flight Number (Flight Number being requested.)
    public String getFlightNumber(){
        return flightNumber;
    }

    // This is for to get Request Time (Timestamp of the request.)
    public long getRequestTime(){
        return requestTime;
    }

    @Override
    public String toString() {
        return "BoardingRequest [Passenger ID= " + passengerId + ", Flight =" + flightNumber + ", Request Time= " + requestTime + "]";
    }
}