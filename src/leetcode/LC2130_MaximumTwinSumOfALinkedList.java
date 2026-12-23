package leetcode;

// LeetCode #2130 - Maximum Twin Sum of a Linked List
// Difficulty: Medium
// Problem: In a linked list of size n (even), the ith node (0-indexed) of the linked list is
//          known as the twin of the (n - 1 - i)th node. The twin sum is the sum of a node and
//          its twin. Return the maximum twin sum of the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: MIDDLE SPLIT + SECOND-HALF REVERSAL + TWO-POINTER MAX (KRISH'S SOLVE - 7 ms)
// =================================================================================================
// - Mechanics:
//     1. Compute `size = getSize(head)` (fast-path `size == 2`).
//     2. Walk `size / 2` steps from `head` so `mid` lands on the start of the second half.
//     3. Reverse the second half (`p2 = reverse(mid)`) and walk `p1 = head` & `p2` together,
//        tracking `max = Math.max(max, p1.val + p2.val)` while `p2 != null`.
//
// Complexity:
//   - Time Complexity: O(N) — Size + split + reverse + twin sum pass.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC2130_MaximumTwinSumOfALinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static int getSize(ListNode head) {
        int size = 0;
        while (head != null) {
            head = head.next;
            size++;
        }
        return size;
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

    // Krish's Accepted Solve (7 ms)
    public int pairSum(ListNode head) {
        int size = getSize(head);
        if (size == 2) {
            return (head.val + head.next.val);
        }
        ListNode mid = head;
        for (int i = 1; i <= (size / 2); i++) {
            mid = mid.next;
        }
        ListNode p1 = head;
        ListNode p2 = reverse(mid);
        int max = Integer.MIN_VALUE;
        while (p2 != null) {
            max = Math.max(max, p1.val + p2.val);
            p1 = p1.next;
            p2 = p2.next;
        }
        return max;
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
        LC2130_MaximumTwinSumOfALinkedList solver = new LC2130_MaximumTwinSumOfALinkedList();

        // Test 1: [5, 4, 2, 1] -> 6
        System.out.println("Test 1 [5,4,2,1]: " + solver.pairSum(buildList(new int[]{5, 4, 2, 1})) + " (Expected: 6)");

        // Test 2: [4, 2, 2, 3] -> 7
        System.out.println("Test 2 [4,2,2,3]: " + solver.pairSum(buildList(new int[]{4, 2, 2, 3})) + " (Expected: 7)");

        // Test 3: [1, 100000] -> 100001
        System.out.println("Test 3 [1,100000]: " + solver.pairSum(buildList(new int[]{1, 100000})) + " (Expected: 100001)");
    }
}
