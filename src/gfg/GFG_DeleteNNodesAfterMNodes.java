package gfg;

// GeeksforGeeks - Delete N nodes after M nodes of a linked list (Lecture 95)
// Difficulty: Easy
// Problem: Given a linked list, delete n nodes after skipping m nodes of a linked list until
//          the last of the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: PREV/CURR TWO-PHASE SKIP & DELETE LOOP (LECTURE 95)
// =================================================================================================
// - Mechanics:
//     1. Keep phase: Advance `curr` `m` times (`i < m && curr != null`) while trailing `prev = curr`
//        so `prev` lands on the last kept node of the current block.
//     2. If `curr == null`, break (no nodes left to delete).
//     3. Delete phase: Advance `curr` `n` times (`i < n && curr != null`) to skip the deleted block.
//     4. Stitch `prev.next = curr;` (links directly to next kept block or `null` at tail).
//
// Complexity:
//   - Time Complexity: O(N) — Each node is visited at most once.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_DeleteNNodesAfterMNodes {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static void linkDelete(Node head, int n, int m) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            for (int i = 0; i < m && curr != null; i++) {
                prev = curr;
                curr = curr.next;
            }
            if (curr == null) {
                break;
            }
            for (int i = 0; i < n && curr != null; i++) {
                curr = curr.next;
            }
            prev.next = curr;
        }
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
        // Test 1: [1, 2, 3, 4, 5, 6, 7, 8, 9], m = 2, n = 3 -> [1, 2, 6, 7]
        Node t1 = buildList(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9});
        linkDelete(t1, 3, 2);
        System.out.println("Test 1 (m=2, n=3): " + listToString(t1) + " (Expected: [1, 2, 6, 7])");

        // Test 2: [9, 1, 3, 5, 9, 4, 10, 1], m = 2, n = 1 -> [9, 1, 5, 9, 10, 1]
        Node t2 = buildList(new int[]{9, 1, 3, 5, 9, 4, 10, 1});
        linkDelete(t2, 1, 2);
        System.out.println("Test 2 (m=2, n=1): " + listToString(t2) + " (Expected: [9, 1, 5, 9, 10, 1])");
    }
}
