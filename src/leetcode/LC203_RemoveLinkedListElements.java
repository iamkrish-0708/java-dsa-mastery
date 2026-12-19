package leetcode;

// LeetCode #203 - Remove Linked List Elements
// Difficulty: Easy
// Problem: Given the head of a linked list and an integer val, remove all the nodes of the
//          linked list that has Node.val == val, and return the new head.
//
// =================================================================================================
// 💡 TECHNIQUE: HEAD-ADVANCE + PREV/CURR IN-PLACE UNLINKING (KRISH'S SOLVE - 1 ms)
// =================================================================================================
// - Mechanics:
//     1. Advance `head` past any leading nodes matching `val` (`while (head != null && head.val == val)`).
//     2. Initialize `prev = head` and guard `curr = (head == null) ? null : head.next`.
//     3. While `curr != null`:
//        - If `curr.val == val`, bypass `curr` via `prev.next = curr.next; curr = prev.next;`
//          (keep `prev` anchored in case of consecutive matches).
//        - Else advance both `prev = curr; curr = curr.next;`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the list.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC203_RemoveLinkedListElements {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Krish's Accepted Solve (1 ms)
    public ListNode removeElements(ListNode head, int val) {
        if (head == null || (head.next == null && head.val == val)) {
            return null;
        }
        if (head.next == null && head.val != val) {
            return head;
        }
        while (head != null && head.val == val) {
            head = head.next;
        }
        ListNode prev = head;
        ListNode curr = (head == null) ? null : head.next;
        while (curr != null) {
            if (curr.val == val) {
                prev.next = curr.next;
                curr = prev.next;
            } else {
                prev = curr;
                curr = curr.next;
            }
        }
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
        LC203_RemoveLinkedListElements solver = new LC203_RemoveLinkedListElements();

        // Test 1: [1, 2, 6, 3, 4, 5, 6], val = 6 -> [1, 2, 3, 4, 5]
        System.out.println("Test 1 ([1,2,6,3,4,5,6], 6): "
                + listToString(solver.removeElements(buildList(new int[]{1, 2, 6, 3, 4, 5, 6}), 6))
                + " (Expected: [1, 2, 3, 4, 5])");

        // Test 2: [], val = 1 -> []
        System.out.println("Test 2 ([], 1): "
                + listToString(solver.removeElements(buildList(new int[]{}), 1))
                + " (Expected: [])");

        // Test 3: [7, 7, 7, 7], val = 7 -> []
        System.out.println("Test 3 ([7,7,7,7], 7): "
                + listToString(solver.removeElements(buildList(new int[]{7, 7, 7, 7}), 7))
                + " (Expected: [])");
    }
}
