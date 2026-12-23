package leetcode;

// LeetCode #2816 - Double a Number Represented as a Linked List
// Difficulty: Medium (Lecture 103)
// Problem: You are given the head of a non-empty linked list representing a non-negative integer
//          without leading zeroes. Return the head of the linked list after doubling it.
//
// =================================================================================================
// 💡 TECHNIQUE: REVERSE -> UNIFIED DIGIT-BY-DIGIT CARRY LOOP -> REVERSE (KRISH'S SOLVE - 6 ms)
// =================================================================================================
// - Mechanics & Trap Avoided:
//     1. Converting the list to an `int`/`long` overflows on 10+ digit inputs (constraints allow
//        up to 10^4 digits).
//     2. Reverse `head`, then run `while (head != null || carry > 0)` with `sum = (val * 2) + carry`,
//        appending `sum % 10` and carrying `sum / 10`.
//     3. Reverse `dummy.next` back to restore forward digit order.
//
// Complexity:
//   - Time Complexity: O(N) — Linear reversals + doubling pass.
//   - Space Complexity: O(N) — Output list nodes (or O(1) if mutating existing nodes in-place).
// =================================================================================================

public class LC2816_DoubleANumberRepresentedAsALinkedList {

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

    // Krish's Accepted Solve (6 ms)
    public ListNode doubleIt(ListNode head) {
        if (head.val == 0) {
            return new ListNode(0);
        }
        int carry = 0;
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        head = reverse(head);
        while (head != null || carry > 0) {
            int val = (head != null) ? head.val : 0;
            int sum = (val * 2) + carry;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            carry = sum / 10;
            head = (head != null) ? head.next : null;
        }
        return reverse(dummy.next);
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
        LC2816_DoubleANumberRepresentedAsALinkedList solver =
                new LC2816_DoubleANumberRepresentedAsALinkedList();

        // Test 1: [1, 8, 9] -> [3, 7, 8]
        System.out.println("Test 1 [1,8,9]: " + listToString(solver.doubleIt(buildList(new int[]{1, 8, 9})))
                + " (Expected: [3, 7, 8])");

        // Test 2: [9, 9, 9] -> [1, 9, 9, 8]
        System.out.println("Test 2 [9,9,9]: " + listToString(solver.doubleIt(buildList(new int[]{9, 9, 9})))
                + " (Expected: [1, 9, 9, 8])");

        // Test 3 (10-digit overflow case): [3,4,5,4,2,5,5,9,9,9] -> [6,9,0,8,5,1,1,9,9,8]
        System.out.println("Test 3 (10 digits): "
                + listToString(solver.doubleIt(buildList(new int[]{3, 4, 5, 4, 2, 5, 5, 9, 9, 9})))
                + " (Expected: [6, 9, 0, 8, 5, 1, 1, 9, 9, 8])");
    }
}
