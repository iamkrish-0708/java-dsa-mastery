package gfg;

// GeeksforGeeks - Insert in Middle of Linked List
// Difficulty: Easy
// Problem: Given the head of a Singly Linked List and a value x, insert that value x in the
//          middle of the Linked List and return the modified list.
//          If even length (N = 2k), insert after the 1st middle (kth node).
//
// =================================================================================================
// 💡 TECHNIQUE: SLOW/FAST WITH fast = head.next (1ST MIDDLE ON EVEN LENGTH) (KRISH'S SOLVE)
// =================================================================================================
// - Key Distinction (`fast = head` vs `fast = head.next`):
//     - `fast = head` lands `slow` on the 2nd middle for even N (used for LC 876 / LC 2095).
//     - `fast = head.next` lands `slow` on the 1st middle for even N (1->2->3->4 stops slow at 2),
//       so inserting right after `slow` places `x` cleanly at index N/2 -> 1->2->x->3->4!
//     - For odd N (1->2->3), `slow` still lands on 2 -> 1->2->x->3.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_InsertInMiddleOfLinkedList {

    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public Node insertInMiddle(Node head, int x) {
        if (head == null) {
            Node newNode = new Node(x);
            head = newNode;
            return head;
        }
        if (head.next == null) {
            Node newNode = new Node(x);
            head.next = newNode;
            return head;
        }
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        Node front = slow.next;
        Node newNode = new Node(x);
        slow.next = newNode;
        newNode.next = front;
        return head;
    }

    // [added] Helper to build list from array
    private static Node buildList(int[] vals) {
        Node dummy = new Node(0);
        Node curr = dummy;
        for (int v : vals) {
            curr.next = new Node(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // [added] Helper to format list for printing
    private static String listToString(Node head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.data);
            if (head.next != null) sb.append(", ");
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        GFG_InsertInMiddleOfLinkedList solver = new GFG_InsertInMiddleOfLinkedList();

        // Test 1: Even length [1, 2, 4] + 3 -> [1, 2, 3, 4] (wait: [1, 2, 4] is odd: after 2 -> [1, 2, 3, 4])
        Node t1 = buildList(new int[]{1, 2, 4});
        System.out.println("Test 1 [1,2,4] insert 3: " + listToString(solver.insertInMiddle(t1, 3)) + " (Expected: [1, 2, 3, 4])");

        // Test 2: Even length [10, 20, 40, 50] + 30 -> [10, 20, 30, 40, 50]
        Node t2 = buildList(new int[]{10, 20, 40, 50});
        System.out.println("Test 2 [10,20,40,50] insert 30: " + listToString(solver.insertInMiddle(t2, 30)) + " (Expected: [10, 20, 30, 40, 50])");

        // Test 3: Single node [1] + 2 -> [1, 2]
        Node t3 = buildList(new int[]{1});
        System.out.println("Test 3 [1] insert 2: " + listToString(solver.insertInMiddle(t3, 2)) + " (Expected: [1, 2])");

        // Test 4: Empty [] + 5 -> [5]
        Node t4 = buildList(new int[]{});
        System.out.println("Test 4 [] insert 5: " + listToString(solver.insertInMiddle(t4, 5)) + " (Expected: [5])");
    }
}
