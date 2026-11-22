public class PassengerList{

    private class Node{
        Passenger data;
        Node next;

        Node(Passenger data){
            this.data = data;
            this.next = null;
        }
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
}