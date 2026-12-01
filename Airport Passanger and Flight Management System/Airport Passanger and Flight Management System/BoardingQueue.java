/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 27.11.2026
 * Description: Implements a Linked List-based FIFO queue to manage passenger boarding requests.
 */

public class BoardingQueue {

    // Inner Node class for the Linked List queue
    private class Node {
        BoardingRequest data;
        Node next;
        Node(BoardingRequest data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;
    private int count;

    // Constructor to initialize an empty queue
    public BoardingQueue() {
        this.front = null;
        this.rear = null;
        this.count = 0;
    }

    // Add a boarding request to the queue.
    public void enqueue(BoardingRequest request) {
        Node newNode = new Node(request);
        if (this.rear == null) {
            this.front = newNode;
            this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        count++;
        System.out.println("Enqueued: " + request);
    }

    // Remove and return the first registration request.
    public BoardingRequest dequeue() {
        if (this.front == null) {
            System.out.println("Queue is empty! Nothing to dequeue.");
            return null;
        }
        BoardingRequest removedRequest = this.front.data;
        this.front = this.front.next;

        if (this.front == null) {
            this.rear = null;
        }
        count--;
        return removedRequest;
    }

    // Return the number of requests in the queue.
    public int size() {
        return count;
    }

    // Print all requests in the queue.
    public void printQueue() {
        if (this.front == null) {
            System.out.println("Boarding Queue is empty.");
            return;
        }
        System.out.println("Current Boarding Queue (Size: " + size() + "):");
        Node current = this.front;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}