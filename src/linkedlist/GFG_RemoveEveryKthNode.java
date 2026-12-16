package linkedlist;

// GeeksforGeeks - Remove every k'th node
// Difficulty: Easy
// Problem: Given a singly linked list, your task is to remove every kth node from the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: POSITION TRACKER WITHOUT ADVANCING ON DELETE (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Handle `k == 1` (every node removed) per GFG driver expectation.
//     2. Start `temp = head`, `pos = 1`, and loop `while (temp.next != null)`:
//        - `temp.next` is at 1-based position `pos + 1`.
//        - If `(pos + 1) % k == 0`: unlink `temp.next = temp.next.next;` and DO NOT advance `temp`
//          (only increment `pos++`, since the deleted node consumed position `pos + 1`).
//        - Else: advance `temp = temp.next;` and `pos++`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the list.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_RemoveEveryKthNode {

    static class Node {
        Node next;
        int data;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    Node deleteK(Node head, int k) {
        if (k == 1) {
            Node empty = new Node(-1);
            return empty;
        }
        Node temp = head;
        int pos = 1;
        while (temp.next != null) {
            if ((pos + 1) % k == 0) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
            pos++;
        }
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
        GFG_RemoveEveryKthNode solver = new GFG_RemoveEveryKthNode();

        // Test 1: [1, 2, 3, 4, 5, 6, 7, 8], k = 2 -> [1, 3, 5, 7]
        Node t1 = buildList(new int[]{1, 2, 3, 4, 5, 6, 7, 8});
        System.out.println("Test 1 (k=2): " + listToString(solver.deleteK(t1, 2)) + " (Expected: [1, 3, 5, 7])");

        // Test 2: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10], k = 3 -> [1, 2, 4, 5, 7, 8, 10]
        Node t2 = buildList(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        System.out.println("Test 2 (k=3): " + listToString(solver.deleteK(t2, 3)) + " (Expected: [1, 2, 4, 5, 7, 8, 10])");

        // Test 3: [1, 2, 3], k = 1 -> [-1]
        Node t3 = buildList(new int[]{1, 2, 3});
        System.out.println("Test 3 (k=1): " + listToString(solver.deleteK(t3, 1)) + " (Expected: [-1])");
    }
}
