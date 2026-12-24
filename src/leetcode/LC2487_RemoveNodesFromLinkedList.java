package leetcode;

// LeetCode #2487 - Remove Nodes From Linked List
// Difficulty: Medium
// Problem: You are given the head of a linked list. Remove every node which has a node with a
//          greater value anywhere to the right side of it. Return the head of the modified list.
//
// =================================================================================================
// 💡 TECHNIQUE: REVERSE -> RUNNING MAX FILTER -> REVERSE (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Pattern Trigger:
//     - Whenever a singly linked list problem depends on values to the RIGHT (like right-side
//       maxima or carry from LSB), reversing the list turns "look right" into "look left"!
// - Mechanics:
//     1. Reverse `head` (the original tail is guaranteed to survive since nothing is to its right).
//     2. Track `maxVal = head.val`, `prev = head`, `curr = head.next`.
//     3. If `curr.val < maxVal`, unlink `prev.next = curr.next`; else update `maxVal = curr.val`
//        and advance `prev = curr`.
//     4. Reverse the filtered list back and return.
//
// Complexity:
//   - Time Complexity: O(N) — Reverse + filter pass + reverse.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC2487_RemoveNodesFromLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }

    // Krish's Accepted Solve (O(N) Time, O(1) Space)
    public ListNode removeNodes(ListNode head) {
        if (head.next == null) {
            return head;
        }
        head = reverse(head);
        int maxVal = head.val;
        ListNode prev = head;
        ListNode curr = head.next;
        while (curr != null) {
            if (curr.val < maxVal) {
                prev.next = curr.next;
                curr = curr.next;
            } else {
                maxVal = curr.val;
                prev = curr;
                curr = curr.next;
            }
        }
        return reverse(head);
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
        LC2487_RemoveNodesFromLinkedList solver = new LC2487_RemoveNodesFromLinkedList();

        // Test 1: [5, 2, 13, 3, 8] -> [13, 8]
        System.out.println("Test 1 [5,2,13,3,8]: "
                + listToString(solver.removeNodes(buildList(new int[]{5, 2, 13, 3, 8})))
                + " (Expected: [13, 8])");

        // Test 2: [1, 1, 1, 1] -> [1, 1, 1, 1]
        System.out.println("Test 2 [1,1,1,1]: "
                + listToString(solver.removeNodes(buildList(new int[]{1, 1, 1, 1})))
                + " (Expected: [1, 1, 1, 1])");
    }
}
