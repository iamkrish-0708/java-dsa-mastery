package stack;

import linkedlist.LinkedListBasics_1;

import java.util.ArrayDeque;
import java.util.Deque;

public class Basics {

    // stack implementation using array
    static class MyStack{
        // data members
        private int[] arr;
        private int capacity;
        private int top;

        // constructor
        public MyStack(int capacity){
            this.capacity = capacity;
            this.arr = new int[capacity];
            this.top = -1;
        }

        /*
           # Functions :-
           1. push - writes element at top + 1 index
           2. pop - deletes element at top index
           3. peek - return element at top index
           4. getSize - return size of stack
           5. isEmpty - return true if stack is empty otherwise false
        */
        public void push(int value){
            if(top >= capacity - 1){
                System.out.println("Stack Overflow !");
                return;
            }
            top++;
            arr[top] = value;
            System.out.println(value + " pushed successfully.");
        }

        public void pop(){
            if(top < 0){
                System.out.println("Stack Underflow !");
                return;
            }
            System.out.println(arr[top] + " popped successfully.");
            top--;
        }

        public void peek(){
            if(top < 0){
                System.out.println("Stack is empty !");
                return;
            }
            System.out.println("Top element : " + arr[top]);
        }

        public int getSize(){
            return (top + 1);
        }

        public boolean isEmpty(){
            return  (top < 0) ? true : false;
        }

        // traversal
        public void traverse(){
            if(top < 0){
                System.out.println("Stack is empty !");
                return;
            }
            int index = top;
            System.out.println("================================================================");
            System.out.print(" | ");
            while(index >= 0){
                System.out.print(arr[index] + " | ");
                index--;
            }
            System.out.println();
            System.out.println("================================================================");
        }
    }

    // stack using linked list
    static class StackLL{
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
        private Node top;
        private int size;

        // constructor
        public StackLL(){
            this.head = null;
            this.top = null;
            this.size = 0;
        }

        /*
           # Functions :-
           1. push - writes element at top + 1 index
           2. pop - deletes element at top index
           3. peek - return element at top index
           4. getSize - return size of stack
           5. isEmpty - return true if stack is empty otherwise false
        */
        public void push(int value){
            if(head == null){
                Node newNode = new Node(value);
                head = newNode;
                top = newNode;
                System.out.println(value + " pushed successfully.");
                size++;
                return;
            }
            Node newNode = new Node(value);
            top.next = newNode;
            top = top.next;
            size++;
            System.out.println(value + " pushed successfully.");
        }

        public void pop(){
            if(head == null){
                System.out.println("Stack Underflow !");
                return;
            }
            if(head == top){
                System.out.println(top.data + " popped successfully.");
                head = null;
                top = null;
                size--;
                return;
            }
            Node temp = head;
            while(temp.next == top){
                temp = temp.next;
            }
            System.out.println(top.data + " popped successfully.");
            top = temp;
            top.next = null;
            size--;
        }

        public void peek(){
            if(head == null){
                System.out.println("Stack is empty !");
                return;
            }
            System.out.println("Top element : " + top.data);
        }

        public int getSize(){
            return size;
        }

        public boolean isEmpty(){
            return  (head == null) ? true : false;
        }

        private void printTopToBottom(Node node) {
            if (node == null) {
                return;
            }

            printTopToBottom(node.next);
            System.out.print(node.data + " | ");
        }

        // traversal
        public void traverse() {
            if (head == null) {
                System.out.println("Stack is empty !");
                return;
            }

            System.out.println("Top to bottom:");
            printTopToBottom(head);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        //Modern way of using stack in java instead of old Stack concrete class
        Deque<Integer> modernStack = new ArrayDeque<>();
        modernStack.push(10);
        modernStack.push(20);
        modernStack.push(30);
        System.out.println(modernStack.pop());
        System.out.println("Topmost element : " + modernStack.peek());
        System.out.println("Size of stack : " + modernStack.size());
        System.out.println("Stack is empty(T/F) : " + modernStack.isEmpty());

        // Stack implementation using array
        MyStack stack = new MyStack(5);
        System.out.println("Stack is empty(T/F) : " + stack.isEmpty());
        stack.pop();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Size of stack : "+stack.getSize());
        System.out.println("Stack is empty(T/F) : " + stack.isEmpty());
        stack.push(4);
        stack.peek();
        stack.push(5);
        stack.push(6);
        stack.traverse();

        // Stack implementation using linked list
        StackLL stackLL = new StackLL();
        System.out.println("Stack is empty(T/F) : " + stackLL.isEmpty());
        stackLL.pop();
        stackLL.push(1);
        stackLL.push(2);
        stackLL.push(3);
        System.out.println("Size of stack : "+stackLL.getSize());
        System.out.println("Stack is empty(T/F) : " + stackLL.isEmpty());
        stackLL.push(4);
        stackLL.peek();
        stackLL.push(5);
        stackLL.push(6);
        stackLL.traverse();


    }
}
