package linked_list;

public class DoublyLL_Basics_1 {

    static class Node{
        int data;
        Node next;
        Node previous;
        // constructor
        Node(int data){
            this.data = data;
            this.next = null;
            this.previous = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    // constructor
    public  DoublyLL_Basics_1(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public int getSize(){
        return size;
    }
    public void insertAtHead(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next = head;
            head.previous = newNode;
//          newNode.previous = null;  by default stays null
            head = newNode;
        }
        System.out.println("\nInsertion at head successfull.");
        size++;
    }

    public void insertAtTail(int data){
        Node newNode = new Node(data);
        if(head == null && tail == null){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.previous = tail;
            tail.next = newNode;
            tail = newNode;
        }
        System.out.println("\nInsertion at tail successfull.");
        size++;
    }

    public void insertAtPosition(int pos,int data){
        if(pos < 1 || pos > size+1){
            System.out.println("\nInvalid position!");
            return;
        }
        else{
            if(pos == 1){
                insertAtHead(data);
                return;
            }
            else if(pos == size+1){
                insertAtTail(data);
                return;
            }
            else {
                Node newNode = new Node(data);
                Node temp = head;
                for(int i=1 ; i <= pos - 2 ; i++){
                    temp = temp.next;
                }
                Node forward = temp.next;
                // EX - 1  <-> 2  <-> 3  <-> 4 (temp)  <-> 5 (forward) ; newNode = 99
                newNode.next = forward;
                newNode.previous = temp;
                temp.next = newNode;
                forward.previous = newNode;
                // EX - 1 <-> 2  <-> 3 <-> 4 (temp) <-> 99 (newNode) <-> 5 (forward)
            }
        }
        System.out.println("\nInsertion at Position " + pos + " successfull.");
        size++;
    }

    public void printList(){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        System.out.println("\n===============================================");
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.print("Null");
        System.out.println("\n===============================================");
        return;
    }

    public void printListBackward(){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        System.out.println("\n===============================================");
        Node temp = tail;
        while(temp != null){
            System.out.print(temp.data + " <-> ");
            temp = temp.previous;
        }
        System.out.print("Null");
        System.out.println("\n===============================================");
        return;
    }

    public void search(int target){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        Node front = head;
        Node back = tail;
        int posF = 1;
        int posB = size;
        while( front != back && front.previous != back ){
            if(front.data == target){
                System.out.println("\nSearch successfull target " + target + " found at " + posF + " position.");
                return;
            }
            else if(back.data == target){
                System.out.println("\nSearch successfull target " + target + " found at " + posB + " position.");
                return;
            }
            front = front.next;
            posF++;
            back = back.previous;
            posB--;
        }
        /*
         * MISTAKE STUDY #1 (Odd-Length Middle Node Skipped):
         * BEFORE: Loop stopped at (front != back), so for odd-sized lists (e.g. size=5, mid=3),
         *         or single-node lists (size=1), the middle node where front == back was NEVER checked!
         * AFTER:  Check (front == back) after the loop to inspect the exact middle node once.
         */
        if(front == back && front.data == target){
            System.out.println("\nSearch successfull target " + target + " found at " + posF + " position.");
            return;
        }
        System.out.println("\nSearch unsuccessfull / Target not found");
    }

    public void updateValue(int oldVal,int newVal){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        boolean flag = false;
        Node front = head;
        Node back = tail;
        while( front != back && front.previous != back ){
            if(front.data == oldVal){
                if(!flag){
                    flag = true;
                }
                front.data = newVal;
            }
            if(back.data == oldVal){
                if(!flag){
                    flag = true;
                }
                back.data = newVal;
            }
            front = front.next;
            back = back.previous;
        }
        /*
         * MISTAKE STUDY #2 (Odd-Length Middle Node Skipped in Update):
         * BEFORE: Same as search() — when front == back on an odd-length list, the middle node wasn't updated.
         * AFTER:  Check (front == back) after the loop so the middle node is also checked & updated.
         */
        if(front == back && front.data == oldVal){
            flag = true;
            front.data = newVal;
        }
        if(flag){
            System.out.println("\n Old Value("+oldVal+") changed to new value("+newVal+") in list.");
        }else{
            System.out.println("\n" + oldVal + " is not present in list.");
        }
    }

    public void delAtHead(){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            Node temp = head.next;
            temp.previous = null;
            head = temp;
        }
        size--;
        System.out.println("\n Deletion at head successfull.");
    }

    public void delAtTail(){
        if(head == null && tail == null){
            System.out.println("\nList is empty.");
            return;
        }
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            Node temp = tail.previous;
            temp.next = null;
            tail = temp;
        }
        size--;
        System.out.println("\n Deletion at tail successfull.");
    }

    public void delAtPosition(int pos){
        if(pos < 1 || pos > size){
            System.out.println("\n Invalid position!");
            return;
        }
        /*
         * MISTAKE STUDY #3 (Double size-- in delAtPosition):
         * BEFORE: if(pos == 1){ delAtHead(); }  // delAtHead() already does size--,
         *         else if(pos == size){ delAtTail(); } // AND then fell through to size-- at the bottom!
         * AFTER:  Add `return;` inside both branches so size is only decremented once.
         */
        if(pos == 1){
            delAtHead();
            return;
        }
        else if(pos == size){
            delAtTail();
            return;
        }
        else{
            Node curr = head;
            for(int i=1 ; i <= pos - 1 ; i++){
                curr = curr.next;
            }
            Node back = curr.previous;
            Node front = curr.next;

            curr.previous = null;
            curr.next = null;

            back.next = front;
            front.previous = back;
        }
        size--;
        System.out.println("\n Deletion at position "+pos+" successfull.");
    }

    public static void main(String[] args) {
        DoublyLL_Basics_1 list = new DoublyLL_Basics_1();
        list.insertAtTail(1);
        list.insertAtHead(99);
        list.insertAtHead(1);
        list.insertAtTail(68);

        list.insertAtPosition(2,1);

        list.printList();
        list.printListBackward();

        list.search(68);

        list.updateValue(1,44);
        list.printList();

        list.delAtHead();
        list.delAtTail();
        list.printList();

        list.delAtPosition(3);
        list.printList();
    }
}
