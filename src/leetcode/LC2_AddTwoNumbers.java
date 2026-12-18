package leetcode;

// LeetCode #2 - Add Two Numbers
// Difficulty: Medium (Top Interview 150)
// Problem: You are given two non-empty linked lists representing two non-negative integers.
//          The digits are stored in reverse order, and each of their nodes contains a single digit.
//          Add the two numbers and return the sum as a linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: SINGLE-LOOP CARRY PROPAGATION (3 ms) & INITIAL 3-LOOP 1ST-TRY SOLVE (3 ms)
// =================================================================================================
// - Mechanics:
//     1. Use `dummy = new ListNode(0, null)` and `temp = dummy` to build the result list.
//     2. Process overlapping digits while `(l1 != null && l2 != null)` with `sum = l1.val + l2.val + carry`.
//     3. Process any remaining tail in `l1` or `l2` while propagating `carry`.
//     4. Emit the final carry node if `carry > 0` when the last digit of both lists is reached.
//     (Note: All 3 loops + carry check can also be unified into `while (l1 != null || l2 != null || carry != 0)`.)
//
// Complexity:
//   - Time Complexity: O(max(M, N)) — Single pass over both lists.
//   - Space Complexity: O(max(M, N)) — Result list length.
// =================================================================================================

public class LC2_AddTwoNumbers {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Unified Single-Loop Carry Propagation (Krish's Accepted Solve - 3 ms)
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0, null);
        ListNode temp = dummy;
        int carry = 0;
        while (l2 != null || l1 != null || carry != 0) {
            int v1 = (l1 != null) ? l1.val : 0;
            int v2 = (l2 != null) ? l2.val : 0;
            int sum = v1 + v2 + carry;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            carry = sum / 10;
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
        return dummy.next;
    }

    // Approach 2: Initial Three-Loop Carry Propagation (Krish's 1st-Try Accepted Solve - 3 ms)
    public ListNode addTwoNumbersThreeLoops(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0, null);
        ListNode temp = dummy;
        int carry = 0;
        while (l2 != null && l1 != null) {
            int sum = l1.val + l2.val + carry;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            carry = sum / 10;
            if (l2.next == null && l1.next == null && carry > 0) {
                temp.next = new ListNode(carry);
                temp = temp.next;
                return dummy.next;
            }
            l1 = l1.next;
            l2 = l2.next;
        }
        while (l1 != null) {
            int sum = l1.val + carry;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            carry = sum / 10;
            if (l1.next == null && carry > 0) {
                temp.next = new ListNode(carry);
                temp = temp.next;
                return dummy.next;
            }
            l1 = l1.next;
        }
        while (l2 != null) {
            int sum = l2.val + carry;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            carry = sum / 10;
            if (l2.next == null && carry > 0) {
                temp.next = new ListNode(carry);
                temp = temp.next;
                return dummy.next;
            }
            l2 = l2.next;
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
        LC2_AddTwoNumbers solver = new LC2_AddTwoNumbers();

        // Test 1: [2, 4, 3] + [5, 6, 4] -> [7, 0, 8]
        System.out.println("Test 1 (342+465): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{2, 4, 3}), buildList(new int[]{5, 6, 4}))) + " (Expected: [7, 0, 8])");

        // Test 2: [0] + [0] -> [0]
        System.out.println("Test 2 (0+0): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{0}), buildList(new int[]{0}))) + " (Expected: [0])");

        // Test 3: [9, 9, 9, 9, 9, 9, 9] + [9, 9, 9, 9] -> [8, 9, 9, 9, 0, 0, 0, 1]
        System.out.println("Test 3 (9999999+9999): " + listToString(solver.addTwoNumbers(
                buildList(new int[]{9, 9, 9, 9, 9, 9, 9}), buildList(new int[]{9, 9, 9, 9}))) + " (Expected: [8, 9, 9, 9, 0, 0, 0, 1])");
    }
}
