package leetcode;

// LeetCode #1290 - Convert Binary Number in a Linked List to Integer
// Difficulty: Easy
// Problem: Given head which is a reference node to a singly-linked list. The value of each node
//          in the linked list is either 0 or 1. The linked list holds the binary representation
//          of a number. Return the decimal value of the number in the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: REVERSE + RECURSIVE POWER-OF-2 ACCUMULATION (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Reverse the list so the least significant bit (2^0) is at `head`.
//     2. Recursively accumulate `ans += Math.pow(2, power) * head.val` while incrementing `power`.
//     (Note: Can also be done in 1 pass without reversing via `ans = ans * 2 + head.val`.)
//
// Complexity:
//   - Time Complexity: O(N) — Reverse + linear recursion.
//   - Space Complexity: O(N) Recursive Stack Space (O(1) with iterative bit-shift/doubling).
// =================================================================================================

public class LC1290_ConvertBinaryNumberInALinkedListToInteger {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static int decimal(ListNode head, int ans, int power) {
        if (head == null) {
            return ans;
        }
        ans += Math.pow(2, power) * head.val;
        head = head.next;
        return decimal(head, ans, power + 1);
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

    // Krish's Accepted Solve (0 ms Beats 100%)
    public int getDecimalValue(ListNode head) {
        head = reverse(head);
        return decimal(head, 0, 0);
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

    public static void main(String[] args) {
        LC1290_ConvertBinaryNumberInALinkedListToInteger solver =
                new LC1290_ConvertBinaryNumberInALinkedListToInteger();

        // Test 1: [1, 0, 1] -> 5
        System.out.println("Test 1 [1,0,1]: " + solver.getDecimalValue(buildList(new int[]{1, 0, 1})) + " (Expected: 5)");

        // Test 2: [0] -> 0
        System.out.println("Test 2 [0]: " + solver.getDecimalValue(buildList(new int[]{0})) + " (Expected: 0)");

        // Test 3: [1, 0, 0] -> 4
        System.out.println("Test 3 [1,0,0]: " + solver.getDecimalValue(buildList(new int[]{1, 0, 0})) + " (Expected: 4)");
    }
}
