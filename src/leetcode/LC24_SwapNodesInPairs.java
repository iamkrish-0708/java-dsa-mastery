package leetcode;

// LeetCode #24 - Swap Nodes in Pairs
// Difficulty: Medium
// Problem: Given a linked list, swap every two adjacent nodes and return its head.
//          You must solve the problem without modifying the values in the list's nodes
//          (i.e., only nodes themselves may be changed).
//
// =================================================================================================
// 💡 TECHNIQUE: DUMMY NODE + IN-PLACE 3-LINK PAIR REWIRING (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Use `dummy = new ListNode(0, head)` and `prev = dummy` so swapping the head pair
//        updates `dummy.next` automatically.
//     2. While at least two nodes remain (`prev.next != null && prev.next.next != null`):
//        - `first = prev.next`, `second = prev.next.next`
//        - Rewire: `first.next = second.next; second.next = first; prev.next = second;`
//        - Advance `prev = first;` (since `first` is now the tail of the swapped pair).
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the list.
//   - Space Complexity: O(1) Auxiliary Space — Constant pointer variables.
// =================================================================================================

public class LC24_SwapNodesInPairs {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Krish's Accepted Solve (0 ms Beats 100%)
    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            first.next = second.next;
            second.next = first;
            prev.next = second;
            prev = first;
        }
        return dummy.next;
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
        LC24_SwapNodesInPairs solver = new LC24_SwapNodesInPairs();

        // Test 1: [1, 2, 3, 4] -> [2, 1, 4, 3]
        ListNode t1 = buildList(new int[]{1, 2, 3, 4});
        System.out.println("Test 1 [1,2,3,4]: " + listToString(solver.swapPairs(t1)) + " (Expected: [2, 1, 4, 3])");

        // Test 2: [1, 2, 3] -> [2, 1, 3]
        ListNode t2 = buildList(new int[]{1, 2, 3});
        System.out.println("Test 2 [1,2,3]: " + listToString(solver.swapPairs(t2)) + " (Expected: [2, 1, 3])");

        // Test 3: [] -> []
        ListNode t3 = buildList(new int[]{});
        System.out.println("Test 3 []: " + listToString(solver.swapPairs(t3)) + " (Expected: [])");

        // Test 4: [1] -> [1]
        ListNode t4 = buildList(new int[]{1});
        System.out.println("Test 4 [1]: " + listToString(solver.swapPairs(t4)) + " (Expected: [1])");
    }
}
