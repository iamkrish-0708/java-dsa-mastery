package gfg;

// GeeksforGeeks - Delete Middle of Linked List (also LeetCode #2095)
// Difficulty: Easy
// Problem: Given a singly linked list, delete the middle of the linked list.
//          If there are even nodes, delete the second middle node.
//          If the linked list contains only 1 node, return null.
//
// =================================================================================================
// 💡 TECHNIQUE: SLOW/FAST MIDDLE FINDING + PREDECESSOR UNLINK (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Single-node guard: if (head.next == null) return null;
//     2. Find the middle node `slow` via slow/fast pointers (lands on the 2nd middle for even N).
//     3. Walk `temp` from `head` until `temp.next == slow`, then unlink `temp.next = temp.next.next`.
//        (Note: tracking `prev = slow` inside the slow/fast loop skips this second walk.)
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_DeleteMiddleOfLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int x) {
            data = x;
            next = null;
        }
    }

    public Node deleteMid(Node head) {
        if (head.next == null) {
            return null;
        }
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        Node temp = head;
        while (temp.next != slow) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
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
        GFG_DeleteMiddleOfLinkedList solver = new GFG_DeleteMiddleOfLinkedList();

        // Test 1: Odd length [1, 2, 3, 4, 5] -> [1, 2, 4, 5]
        Node t1 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 1 [1,2,3,4,5]: " + listToString(solver.deleteMid(t1)) + " (Expected: [1, 2, 4, 5])");

        // Test 2: Even length [2, 4, 6, 7, 5, 1] -> [2, 4, 6, 5, 1]
        Node t2 = buildList(new int[]{2, 4, 6, 7, 5, 1});
        System.out.println("Test 2 [2,4,6,7,5,1]: " + listToString(solver.deleteMid(t2)) + " (Expected: [2, 4, 6, 5, 1])");

        // Test 3: Single node [1] -> []
        Node t3 = buildList(new int[]{1});
        System.out.println("Test 3 [1]: " + listToString(solver.deleteMid(t3)) + " (Expected: [])");
    }
}
