package leetcode;

// LeetCode #2095 - Delete the Middle Node of a Linked List
// Difficulty: Medium
// Problem: You are given the head of a linked list. Delete the middle node, and return the head
//          of the modified linked list. The middle node of a linked list of size n is the
//          floor(n / 2)th node from the start using 0-based indexing.
//
// =================================================================================================
// 💡 TECHNIQUE: SINGLE-PASS SLOW/FAST — PREV TRACKING (4 ms) & FAST HEAD-START (3 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Single-node guard: if (head.next == null) return null;
//     2. Track `prev = slow` right before advancing `slow = slow.next` inside the slow/fast loop.
//     3. When the loop ends, `slow` is at the exact middle node and `prev` is guaranteed to be
//        its predecessor -> unlink in one step: `prev.next = prev.next.next`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the linked list.
//   - Space Complexity: O(1) Auxiliary Space — Three pointer references.
// =================================================================================================

public class LC2095_DeleteTheMiddleNodeOfALinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Fast Head-Start (fast = head.next.next) — No prev variable needed (Krish's 3 ms Solve)
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head.next.next;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    // Approach 2: Single-Pass Slow/Fast with prev Tracking (Krish's Initial Accepted Solve - 4 ms)
    public ListNode deleteMiddleWithPrev(ListNode head) {
        if (head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            prev = slow;
            slow = slow.next;
        }
        prev.next = prev.next.next;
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
        LC2095_DeleteTheMiddleNodeOfALinkedList solver = new LC2095_DeleteTheMiddleNodeOfALinkedList();

        // Test 1: [1, 3, 4, 7, 1, 2, 6] -> [1, 3, 4, 1, 2, 6]
        ListNode t1 = buildList(new int[]{1, 3, 4, 7, 1, 2, 6});
        System.out.println("Test 1 [1,3,4,7,1,2,6]: " + listToString(solver.deleteMiddle(t1)) + " (Expected: [1, 3, 4, 1, 2, 6])");

        // Test 2: [1, 2, 3, 4] -> [1, 2, 4]
        ListNode t2 = buildList(new int[]{1, 2, 3, 4});
        System.out.println("Test 2 [1,2,3,4]: " + listToString(solver.deleteMiddle(t2)) + " (Expected: [1, 2, 4])");

        // Test 3: [2, 1] -> [2]
        ListNode t3 = buildList(new int[]{2, 1});
        System.out.println("Test 3 [2,1]: " + listToString(solver.deleteMiddle(t3)) + " (Expected: [2])");

        // Test 4: [1] -> []
        ListNode t4 = buildList(new int[]{1});
        System.out.println("Test 4 [1]: " + listToString(solver.deleteMiddle(t4)) + " (Expected: [])");
    }
}
