package gfg;

// GeeksforGeeks - Pairwise Swap in Linked List
// Difficulty: Easy
// Problem: Given a singly linked list, swap elements pairwise.
//          For example, if the linked list is 1 -> 2 -> 3 -> 4 -> 5, then the function should
//          change it to 2 -> 1 -> 4 -> 3 -> 5.
//
// =================================================================================================
// 💡 TECHNIQUE: PAIRWISE LEFT/RIGHT POINTER DATA SWAP (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics & Key Guard:
//     1. Initialize `left = head`, `right = head.next`.
//     2. Loop `while (right != null)` (NOT `right.next != null`, which would skip the last pair
//        in even-length lists like [1, 2] or [1, 2, 3, 4]!).
//     3. Swap `left.data` and `right.data`, then advance `left = right.next` and guard
//        `right = (left != null) ? left.next : null` to avoid NPE at the end of even lists.
//     (Note: For LC 24 Swap Nodes in Pairs, node links must be rewired rather than swapping data.)
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the list.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_PairwiseSwapInLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int x) {
            data = x;
            next = null;
        }
    }

    public Node pairwiseSwap(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node left = head;
        Node right = head.next;
        while (right != null) {
            int t = left.data;
            left.data = right.data;
            right.data = t;

            left = right.next;
            right = (left != null) ? left.next : null;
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
        GFG_PairwiseSwapInLinkedList solver = new GFG_PairwiseSwapInLinkedList();

        // Test 1: Even length [1, 2, 3, 4] -> [2, 1, 4, 3]
        Node t1 = buildList(new int[]{1, 2, 3, 4});
        System.out.println("Test 1 [1,2,3,4]: " + listToString(solver.pairwiseSwap(t1)) + " (Expected: [2, 1, 4, 3])");

        // Test 2: Odd length [1, 2, 3, 4, 5] -> [2, 1, 4, 3, 5]
        Node t2 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 2 [1,2,3,4,5]: " + listToString(solver.pairwiseSwap(t2)) + " (Expected: [2, 1, 4, 3, 5])");

        // Test 3: Single node [1] -> [1]
        Node t3 = buildList(new int[]{1});
        System.out.println("Test 3 [1]: " + listToString(solver.pairwiseSwap(t3)) + " (Expected: [1])");
    }
}
