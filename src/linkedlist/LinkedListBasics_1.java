package linkedlist;

import jdk.swing.interop.SwingInterOpUtils;

public class LinkedListBasics_1 {

    //Node structure
    static class Node{
        int data;
        Node next;

        // constructor
        Node(int data){
            this.data = data;
            this.next = null; // whenever new node adds it should point to null
        }
    }

    //Data members
    private Node head;
    private Node tail;
    private int size;

    // constructor
    public LinkedListBasics_1(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // insert node at head and tail functions

    public void insertAtHead(int data){
        Node newNode = new Node(data);
        // empty linked list case
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        // increment size of linked list
        size++;
    }

    public void insertAtTail(int data){
        Node newNode = new Node(data);
        // empty linked list case
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        // increment size of linked list
        size++;
    }

    // insert node at any position

    public void insertAtPosition(int position , int data){
        if( position < 1 || position > size + 1 ){
            System.out.println("Invalid position !");
            return;
        }
        if( position == 1 ){
            insertAtHead(data);
            return;
        }
        if( position == size + 1 ){
            insertAtTail(data);
            return;
        }
        // insertion on position in between head and tail
        Node prevNode = head; // prevNode is going to be used to find previous node with respect to position
        for(int i=1 ; i <= (position - 2) ; i++){
            prevNode = prevNode.next;
        }
        Node newNode = new Node(data);
        newNode.next = prevNode.next; // newNode directly stores address of node pre existing at the position
        prevNode.next = newNode;      // prevNode directly stores address of newNode
        // by doing above steps we won't lose any node and successfully place node at particular position
        size++;
    }

    // print a linked list

    public void printList(){
        Node temp = head;
        while(temp != null){
            System.out.print(" " + temp.data + " ->");
            temp = temp.next;
        }
        System.out.print(" Null");
        return;
    }

    // basic get function

    public boolean isEmpty(){
        return head == null;
    }
    public int getSize(){
        return size;
    }

    public int getHead(){
        if(head == null){
            return -1;
        }
        return head.data;
    }

    public int getTail(){
        if(tail == null){
            return -1;
        }
        return tail.data;
    }

    public void clear(){
        head = null;
        tail = null;
        size = 0;
    }

    public int[] search(int target){
        int[] ans = new int[2];
        if(head == null){
            ans[0] = 0;
            return ans;
        }
        Node temp = head;
        int position = 1;
        while(temp != null){
            if(temp.data == target){
                ans[0] = 1;
                ans[1] = position;
                return ans;
            }
            temp = temp.next;
            position++;
        }
        ans[0] = 0;
        return ans;
    }

    public void updateAtPosition(int pos,int newData){
        if(pos < 1 || pos > size){
            System.out.println("Position does not exist in linked list.");
            return;
        }
        Node temp = head;
        for(int i=1 ; i <= pos-1 ; i++){
            temp = temp.next;
        }
        System.out.println("New data updated at Position " + pos);
        temp.data = newData;
        return;
    }

    public void updateByValue(int oldVal,int newVal){
        if(head == null){
            System.out.println("Linked list is empty.");
            return;
        }
        boolean flag = false;
        Node temp = head;
        while(temp != null) {
            if(temp.data == oldVal){
                temp.data = newVal;
                flag = true;
            }
            temp = temp.next;
        }
        if(flag){
            System.out.println("\n" + oldVal + " is updated to " + newVal + " in linked list.");
        }else {
            System.out.println("\n" + oldVal + " does not exist in linked list.");
        }
    }

    public void delAtHead(){
        if(head == null){
            System.out.println("List is empty.");
            return;
        }
        if(size == 1){
            clear();
            return;
        }
        head = head.next;
        size--;
        System.out.println("\nDeleted head node successfully.");
    }

    public void delAtTail(){
        if(tail == null){
            System.out.println("List is empty.");
            return;
        }
        if(size == 1){
            clear();
            return;
        }
        Node temp = head;
        for(int i = 1; i<= size-2;i++){
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        size--;
        System.out.println("\nDeleted tail node successfully.");
    }

    public void delAtPosition(int pos){
        if(pos < 1 || pos > size){
            System.out.println("Position is invalid. Hence deletion cannot be implemented.");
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
        Node prev = head;
        for(int i=1; i<= pos - 2; i++){
            prev = prev.next;
        }
        Node curr = prev.next;
        Node forward = curr.next;
        prev.next = forward;
        curr = null;
        size--;
        System.out.println("\nDeletion successful.");
    }

    public void delByValue(int val){
        if(head == null && tail == null){
            System.out.println("Position is invalid. Hence deletion cannot be implemented.");
            return;
        }
        Node temp = head;
        int pos = 1;
        while(temp != null){
            if(temp.data == val){
                if(pos == 1){
                    delAtHead();
                    return;
                }
                else if(pos == size){
                    delAtTail();
                    return;
                }
                else{
                    delAtPosition(pos);
                    return;
                }
            }
            temp = temp.next;
            pos++;
        }
        System.out.println("\nDeletion unsuccessfull because value is absent in list.");
    }

    public static void main(String[] args) {
        LinkedListBasics_1 list = new LinkedListBasics_1();

        // === TESTING BASIC FUNCTIONS ===
        if(list.isEmpty()){
            System.out.println("Linked List is Empty !");
        }else{
            System.out.println("Linked List is not Empty !");
        }

        if(list.getHead() == -1){
            System.out.println("Linked List is Empty !");
        }else{
            System.out.println("Head = " + list.getHead());
        }

        if(list.getTail() == -1){
            System.out.println("Linked List is Empty !");
        }else{
            System.out.println("Tail = " + list.getTail());
        }

        if(list.getSize() == 0){
            System.out.println("Linked List is Empty !");
        }else{
            System.out.println("Size = " + list.getSize());
        }

        // TESTING INSERTION AND PRINTING FUNCTIONS
        list.insertAtHead(2);
        list.insertAtHead(1);
        list.insertAtTail(3);
        list.insertAtPosition(2,99);

        list.printList();

        System.out.println("Is List Empty? : " + list.isEmpty());
        System.out.println("Head Element   : " + list.getHead());
        System.out.println("Tail Element   : " + list.getTail());
        System.out.println("List Size      : " + list.getSize());

        // === SEARCH FUNCTION CHECK ===
        int target = 3;
        int[] search = list.search(target);
        if(search[0] == 1){
            System.out.println(target + " is present in linked list at " + search[1] + " position.");
        }else{
            System.out.println(target + " is not present in linked list.");
        }

        // === UPDATE AT POSITION FUNCTION CHECK ===
        list.updateAtPosition(2,666);
        list.printList();

        // === UPDATE BY VALUE FUNCTION CHECK ===
        list.updateByValue(666,777);
        list.printList();

        // === DELETE FUNCTIONS CHECK ===
        list.delByValue(3);
        System.out.println();
        list.printList();
        list.delAtPosition(2);
        System.out.println();
        list.printList();
        list.delAtHead();
        System.out.println();
        list.printList();
        list.delAtTail();
        System.out.println();
        list.printList();


        // TESTING CLEAR FUNCTION
        list.clear();
        System.out.println();
        list.printList();
    }
}
