class Node{
    int data;
    Node next;
    Node(int d){
        data = d;
        next = null;
    }
}

public class Passenger {

    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;
    
}

class LinkedList{

    public static LinkedList addPassenger (LinkedList passengerList, p){

    }

    public static LinkedList removePassenger(int id){

    }

    public boolean findPassenger(Node head, int id){

    }

    public static void printList(LinkedList list) {
        Node currNode = list.head;
        System.out.print("Passenger List: ");

        while (currNode != null) {

            System.out.print(currNode.data + " ");
            currNode = currNode.next;
        }
    }
}

public static void main(String[] args) {


}