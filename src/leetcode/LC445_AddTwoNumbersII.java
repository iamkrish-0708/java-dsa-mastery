package leetcode;

// LeetCode #445 - Add Two Numbers II
// Difficulty: Medium
// Problem: You are given two non-empty linked lists representing two non-negative integers.
//          The most significant digit comes first and each of their nodes contains a single digit.
//          Add the two numbers and return the sum as a linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: REVERSE -> UNIFIED CARRY LOOP -> REVERSE (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Reverse both `l1` and `l2` so least significant digits align at the heads.
//     2. Run the unified single loop `while (t1 != null || t2 != null || carry > 0)` with ternary
//        0-fallbacks (`val1`, `val2`) and append `new ListNode(sum % 10)`.
//     3. Reverse `dummy.next` back so the most significant digit is at the head.
//
// Complexity:
//   - Time Complexity: O(max(M, N)) — Linear reversals + addition pass.
//   - Space Complexity: O(max(M, N)) — Output list length.
// =================================================================================================

public class LC445_AddTwoNumbersII {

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

    // Krish's Accepted Solve
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1 = reverse(l1);
        l2 = reverse(l2);
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        ListNode t1 = l1;
        ListNode t2 = l2;
        int carry = 0;
        while (t1 != null || t2 != null || carry > 0) {
            int val1 = (t1 != null) ? t1.val : 0;
            int val2 = (t2 != null) ? t2.val : 0;
            int sum = val1 + val2 + carry;
            int digit = sum % 10;
            temp.next = new ListNode(digit);
            temp = temp.next;
            carry = sum / 10;
            t1 = (t1 != null) ? t1.next : null;
            t2 = (t2 != null) ? t2.next : null;
        }
        ListNode ans = dummy.next;
        ans = reverse(ans);
        return ans;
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
        LC445_AddTwoNumbersII solver = new LC445_AddTwoNumbersII();

        // Test 1: [7, 2, 4, 3] + [5, 6, 4] -> [7, 8, 0, 7]
        System.out.println("Test 1 (7243+564): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{7, 2, 4, 3}), buildList(new int[]{5, 6, 4}))) + " (Expected: [7, 8, 0, 7])");

        // Test 2: [2, 4, 3] + [5, 6, 4] -> [8, 0, 7]
        System.out.println("Test 2 (243+564): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{2, 4, 3}), buildList(new int[]{5, 6, 4}))) + " (Expected: [8, 0, 7])");

        // Test 3: [0] + [0] -> [0]
        System.out.println("Test 3 (0+0): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{0}), buildList(new int[]{0}))) + " (Expected: [0])");
    }
}
