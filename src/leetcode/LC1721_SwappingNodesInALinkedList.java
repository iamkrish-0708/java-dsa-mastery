package leetcode;

// LeetCode #1721 - Swapping Nodes in a Linked List
// Difficulty: Medium
// Problem: You are given the head of a linked list, and an integer k. Return the head of the
//          linked list after swapping the values of the kth node from the beginning and the
//          kth node from the end (the list is 1-indexed).
//
// =================================================================================================
// 💡 TECHNIQUE: K-TH FROM START + K-TH FROM END TWO-POINTER GAP (KRISH'S SOLVE - 1 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Advance `front` by `k - 1` steps from `head` so it lands on the kth node from start.
//     2. Advance `fast` by `k` steps from `head`, then move `fast` and `back` together until
//        `fast == null` — `back` lands directly on the kth node from end (even when k == size).
//        (Note: `fast` after `k` steps is simply `front.next`, so both can share one pass.)
//     3. Swap `front.val` and `back.val` (no pointer rewiring needed; self-swap when front == back
//        is safe).
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space — Constant pointer variables.
// =================================================================================================

public class LC1721_SwappingNodesInALinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: 1-Pass Two-Pointer Gap using fast = front.next (Krish's Accepted Solve - 1 ms)
    public ListNode swapNodes(ListNode head, int k) {
        ListNode front = head;
        for (int i = 1; i <= k - 1; i++) {
            front = front.next;
        }
        ListNode fast = front.next;
        ListNode back = head;
        while (fast != null) {
            fast = fast.next;
            back = back.next;
        }
        int t = front.val;
        front.val = back.val;
        back.val = t;
        return head;
    }

    // Approach 2: Separate k-step fast loop (Krish's Initial Accepted Solve - 2 ms)
    public ListNode swapNodesInitial(ListNode head, int k) {
        ListNode front = head;
        for (int i = 1; i <= k - 1; i++) {
            front = front.next;
        }
        ListNode fast = head;
        ListNode back = head;
        for (int i = 1; i <= k; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            back = back.next;
        }
        int t = front.val;
        front.val = back.val;
        back.val = t;
        return head;
    }

    // [added] Helper to build list from array
    private static ListNode buildList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // [added] Helper to format list for printing
    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(", ");
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        LC1721_SwappingNodesInALinkedList solver = new LC1721_SwappingNodesInALinkedList();

        // Test 1: [1, 2, 3, 4, 5], k = 2 -> [1, 4, 3, 2, 5]
        ListNode t1 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 1 ([1,2,3,4,5], k=2): " + listToString(solver.swapNodes(t1, 2)) + " (Expected: [1, 4, 3, 2, 5])");

        // Test 2: [7, 9, 6, 6, 7, 8, 3, 0, 9, 5], k = 5 -> [7, 9, 6, 6, 8, 7, 3, 0, 9, 5]
        ListNode t2 = buildList(new int[]{7, 9, 6, 6, 7, 8, 3, 0, 9, 5});
        System.out.println("Test 2 (k=5): " + listToString(solver.swapNodes(t2, 5)) + " (Expected: [7, 9, 6, 6, 8, 7, 3, 0, 9, 5])");

        // Test 3: [1], k = 1 -> [1]
        ListNode t3 = buildList(new int[]{1});
        System.out.println("Test 3 ([1], k=1): " + listToString(solver.swapNodes(t3, 1)) + " (Expected: [1])");

        // Test 4: [1, 2], k = 1 -> [2, 1]
        ListNode t4 = buildList(new int[]{1, 2});
        System.out.println("Test 4 ([1,2], k=1): " + listToString(solver.swapNodes(t4, 1)) + " (Expected: [2, 1])");
    }
}
