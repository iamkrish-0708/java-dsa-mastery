package linkedlist;

public class Circular_DoublyLL {

    //Node structure
    static class Node{
        int data;
        Node prev;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    //Data members
    private Node head;
    private Node tail;
    private int size;

    //Constructor
    public Circular_DoublyLL(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public boolean isEmpty(){
        return (head == null && tail == null);
    }

    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = newNode;
            tail = newNode;
            tail.next = head;
            head.prev = tail;
        }
        else{
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            head.prev = tail;
            tail.next = head;
        }
        size++;
        System.out.println("\nInsertion at head successfull.");
    }

    public void insertAtTail(int data){
        Node newNode = new Node(data);
        if(isEmpty()){
            head = newNode;
            tail = newNode;
            tail.next = head;
            head.prev = tail;
        }
        else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
            tail.next = head;
            head.prev = tail;
        }
        size++;
        System.out.println("\nInsertion at tail successfull.");
    }

    public void insertAtPosition(int pos,int data){
        if(pos < 1 || pos > size + 1){
            System.out.println("\nInvalid position!");
            return;
        }
        if(pos==1){
            insertAtHead(data);
            return;
        }
        if(pos==size+1){
            insertAtTail(data);
            return;
        }else {
            Node prevNode = head;
            for (int i = 1; i <= pos - 2; i++) {
                prevNode = prevNode.next;
            }
            Node nextNode = prevNode.next;
            Node newNode = new Node(data);

            prevNode.next = newNode;
            nextNode.prev = newNode;

            newNode.next = nextNode;
            newNode.prev = prevNode;

            System.out.println("\nInsertion at "+pos+" position successfull.");
            size++;
        }
    }

    public void printList(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        Node temp = head;
        System.out.println();
        System.out.println("==========================================================");
        System.out.print("(Back to tail)<->");
        do {
            System.out.print(temp.data+"<->");
            temp = temp.next;
        }while(temp != head);
        System.out.print("(Back to head)");
        System.out.println();
        System.out.println("==========================================================");
    }

    public void search(int target){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        Node front = head;
        Node back = tail;
        int posF = 1;
        int posB = size;
        do {
            if (front.data == target) {
                System.out.println("\nSearch successfull target " + target + " found at " + posF + " position.");
                return;
            } else if (back.data == target) {
                System.out.println("\nSearch successfull target " + target + " found at " + posB + " position.");
                return;
            }
            front = front.next;
            posF++;
            back = back.prev;
            posB--;
        } while (front != back && front.prev != back);

        if(front == back){
            if(front.data == target){
                System.out.println("\nTarget " + target + " found at " + posF + " position.");
                return;
            }
        }
        System.out.println("\nSearch unsuccessfull / Target not found");
    }

    public void delAtHead(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            Node newHead = head.next;
            head.prev = null;
            head = newHead;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        System.out.println("\n Deletion at head successfull.");
    }

    public void delAtTail(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            Node newTail = tail.prev;
            tail.next = null;
            tail = newTail;
            tail.next = head;
            head.prev = tail;
        }
        size--;
        System.out.println("\n Deletion at tail successfull.");
    }

    public void delAtPosition(int pos){
        if(pos < 1 || pos > size){
            System.out.println("\n Invalid position!");
            return;
        }
        if(pos == 1){
            delAtHead();
            return;
        }
        else if(pos == size){
            delAtTail();
            return;
        }
        else{
            Node prevNode = head;
            for(int i=1 ; i <= pos - 2 ; i++){
                prevNode = prevNode.next;
            }
            Node nextNode = prevNode.next.next;
            Node delNode = prevNode.next;

            delNode.prev = null;
            delNode.next = null;

            nextNode.prev = prevNode;
            prevNode.next = nextNode;
        }
        size--;
        System.out.println("\n Deletion at position "+pos+" successfull.");
    }

    public static void main(String[] args) {
        Circular_DoublyLL list = new Circular_DoublyLL();
        list.insertAtHead(3);
        list.insertAtTail(4);
        list.insertAtHead(1);
        list.insertAtPosition(2,2);


        list.printList();

        list.search(3);

        list.insertAtHead(99);
        list.printList();
        list.delAtHead();
        list.printList();

        list.insertAtTail(44);
        list.printList();
        list.delAtTail();
        list.printList();

        list.insertAtPosition(3,95);
        list.printList();
        list.delAtPosition(3);
        list.printList();
    }
}
