/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 27.11.2026
 */

public class BoardingQueue {

    private class Queue{
        BoardingRequest data;
        Queue next;

        Queue(BoardingRequest data){
            this.data = data;
            this.next = null;
        }
    }

    private Queue front;
    private Queue rear;
    private int count;

    public BoardingQueue(){

        this. front = null;
        this.rear = null;
        this.count = 0;
    }

    public boolean frontChecker(){
        return (front == null);
    }

    public boolean rearChecker(){
        return (rear == null);
    }

    // For add a boarding request
    public void enqueue(BoardingRequest request) {
        Queue newQueue = new Queue(request);
        if (rearChecker()) {
            front = newQueue;
            rear = newQueue;
        } else {
            rear.next = newQueue;
            rear = newQueue;
        }
        count ++;
        System.out.println("Added to queue: " + request);
    }

    // For remove and return the first request
    public BoardingRequest dequeue() {
        if (frontChecker()) {
            System.out.println("Queue is empty.");
            return null;
        }
        BoardingRequest dequeuedRequest = front.data;
        front = front.next;
        if (frontChecker()){
            rear = null;
        }
        count --;
        return dequeuedRequest;
    }

    // For return the number of requests
    public int size() {
        return count;
    }

    // Print the all requests
    public void printQueue() {
        if (frontChecker()) {
            System.out.println("Boarding Queue is empty.");
            return;
        }
        System.out.println("Current Boarding Queue:");
        System.out.println("(This queue's size is " + size() + ".)");
        Queue current = front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.print("\n");
    }
}