/**
 * Course: CENG 201 - Data Structures and Algorithms
 * Project: Topic 2 - Airport Passenger and Flight Management System
 * Student Name: Sinan Mert Saranç
 * Student ID: 250446002
 * Date: 23.11.2026
 * Description: Singly linked list implementation to manage passengers.
 */

public class PassengerList{

    private class Node{
        Passenger data;
        Node next;

        Node(Passenger data){
            this.data = data;
            this.next = null;
        }
    }
    private Node head;

    public PassengerList(){
        this.head = null;
    }

    // Add a passsenger to passenger list
    public void addPassenger(Passenger p){

        Node newNode = new Node(p);

        if (this.head == null){
            this.head = newNode;
        } else {
            Node last = this.head;
            while (last.next != null){
                last = last.next;
            }
            last.next = newNode;
        }
    }

    // Remove a passenger from passenger list
    public void removePassenger(int id){

        Node currNode = this.head, prev = null;

        if (currNode != null && currNode.data.getPassengerId() == id) {
            this.head = currNode.next;
            return;
        }

        while (currNode != null && currNode.data.getPassengerId() != id){
            prev = currNode;
            currNode = currNode.next;
        }

        if (currNode != null){
            prev.next = currNode.next;
        }

        if (currNode == null){
            return;
        }
    }

    // Searchs a passenger by using passenger id
    public Passenger findPassenger(int id){
        Node currNode = this.head;

        while (currNode!= null){
            if (currNode.data.getPassengerId() == id){
                return currNode.data;
            }
            currNode = currNode.next;
        }
        return null;
    }

    // For print passenger list
    public void printList() {
        Node currNode = this.head;

        System.out.println("Passenger List: ");

        while (currNode != null) {
            System.out.println(currNode.data);
            currNode = currNode.next;
        }
    }
}
