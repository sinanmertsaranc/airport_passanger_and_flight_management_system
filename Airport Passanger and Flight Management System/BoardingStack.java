/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 03.12.2026
 * Description: Implements a Linked List-based LIFO stack to manage recent boarding records.
 */

public class BoardingStack {

    // Inner Node class for the Linked List stack
    private class Node {
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data= data;
            this.next =null;
        }
    }
    private Node top;

    public BoardingStack() {
        this.top = null;
    }

    // Add a drop record.
    public void push(BoardingRecord record) {
        Node newNode = new Node(record);
        newNode.next= this.top;
        this.top= newNode;
        System.out.println("Pushed: " +record);
    }

    // Remove and return the top record.
    public BoardingRecord pop() {
        if (this.top == null) {
            System.out.println("Stack is empty! Nothing to pop.");
            return null;
        }
        BoardingRecord poppedRecord =this.top.data;
        this.top = this.top.next;
        return poppedRecord;
    }

    // View the most recent record without removing it.
    public BoardingRecord peek() {
        if (this.top== null) {
            return null;
        }
        return this.top.data;
    }

    // Print all drop records.
    public void printStack() {
        if (this.top== null) {
            System.out.println("Boarding Stack is empty.");
            return;
        }
        System.out.println("Current Boarding Stack (Top to Bottom):");
        Node current = this.top;
        while (current!=null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}