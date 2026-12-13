package linkedlist;

public class Circular_SinglyLL {

    //Node structure
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    //Data members
    private Node head;
    private Node tail;
    private int size;

    //Constructor
    public Circular_SinglyLL(){
        this.head = null;
        this.tail = null;
        size = 0;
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
        }
        else{
            newNode.next = head;
            head = newNode;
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
        }
        else{
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
        size++;
        System.out.println("\nInsertion at tail successfull.");
    }

    public void insertAtPosition(int pos,int data){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(pos < 1 || pos > size + 1){
            System.out.println("\nInvalid position!");
            return;
        }
        if(pos == 1){
            insertAtHead(data);
            return;
        }
        if(pos == size + 1){
            insertAtTail(data);
            return;
        }
        Node prevNode = head;
        for(int i=1 ; i <= pos - 2; i++){
            prevNode = prevNode.next;
        }
        Node currNode = new Node(data);
        Node nextNode = prevNode.next;

        prevNode.next = currNode;
        currNode.next = nextNode;

        size++;
        System.out.println("\nInsertion at "+pos+" position successfull.");
    }

    public void printList(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        System.out.println("\n====================================================");
        System.out.print("\n");

        Node curr = head;

        do {
            System.out.print(curr.data + "->");
            curr = curr.next;
        }while (curr != head);
        System.out.print("(Back to head)");

        System.out.println("\n====================================================");
    }

    public void search(int target){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }

        Node curr = head;
        int pos = 1;
        do {
            if(curr.data == target){
                System.out.println("\nTarget "+target+" found at "+pos+" position.");
                return;
            }
            curr = curr.next;
            pos++;
        }while (curr != head);
        System.out.println("\nTarget "+target+" not found.");
    }

    public void delAtHead(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail ){
            head.next = null;
            head = null;
            tail = null;
        }else {
            Node temp = head;
            head = head.next;
            temp.next = null;
            tail.next = head;
        }
        size--;
        System.out.println("\nDeletion at head successfull.");
    }

    public void delAtTail(){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail ){
            head.next = null;
            head = null;
            tail = null;
        }else{
            Node temp = head;
            while(temp.next != tail){
                temp = temp.next;
            }
            tail.next = null;
            tail = temp;
            tail.next = head;
        }
        size--;
        System.out.println("\nDeletion at tail successfull.");
    }

    public void delAtPosition(int pos){
        if(isEmpty()){
            System.out.println("\nList is empty.");
            return;
        }
        if(pos < 1 || pos > size){
            System.out.println("\nInvalid position!");
            return;
        }
        if(pos == 1){
            delAtHead();
            return;
        }
        if(pos == size){
            delAtTail();
            return;
        }
        Node prevNode = head;
        for(int i=1; i <= pos - 2;i++){
            prevNode = prevNode.next;
        }
        Node curr = prevNode.next;
        prevNode.next = prevNode.next.next;
        curr.next = null;
        size--;
        System.out.println("\nDeletion at "+pos+" position successfull.");
    }

    public static void main(String[] args) {
        Circular_SinglyLL list = new Circular_SinglyLL();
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
