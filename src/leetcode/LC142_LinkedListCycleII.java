package leetcode;

// LeetCode #142 - Linked List Cycle II
// Difficulty: Medium
// Problem: Given the head of a linked list, return the node where the cycle begins. If there is
//          no cycle, return null. Do not modify the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: FLOYD'S CYCLE DETECTION + HEAD RESET (KRISH'S ACCEPTED SOLVE - REVISIT!)
// =================================================================================================
// - Mechanics & Why the Reset Works:
//     1. Phase 1 (Detect Meeting Point): Run `slow` (1x) and `fast` (2x) until `slow == fast`.
//        (Note: The meeting point is inside the cycle, NOT necessarily the cycle start!)
//     2. Phase 2 (Find Cycle Start): Reset `slow = head`, keep `fast` at the meeting point, and
//        advance BOTH 1 step at a time until `slow == fast`.
//        - Proof: Let `a` = distance from `head` to cycle start, `b` = distance from cycle start
//          to meeting point, `c` = cycle length. Since `fast` traveled 2x `slow`:
//          2(a + b) = a + b + k*c  =>  a = k*c - b  (distance from head == distance from meeting!).
//     (Interview Backup: `HashSet<ListNode>` returns the cycle entry on first `!seen.add(temp)`.)
//
// Complexity:
//   - Time Complexity: O(N) — Phase 1 + Phase 2 linear traversal.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC142_LinkedListCycleII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Krish's Accepted Solve (Floyd's Cycle + Head Reset)
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        LC142_LinkedListCycleII solver = new LC142_LinkedListCycleII();

        // Test 1: [3, 2, 0, -4], pos = 1 (tail -> node 2) -> 2
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;
        ListNode res1 = solver.detectCycle(n1);
        System.out.println("Test 1 (Cycle starts at 2): " + (res1 != null ? res1.val : "null") + " (Expected: 2)");

        // Test 2: [1, 2], pos = 0 (tail -> node 1) -> 1
        ListNode a1 = new ListNode(1);
        ListNode a2 = new ListNode(2);
        a1.next = a2;
        a2.next = a1;
        ListNode res2 = solver.detectCycle(a1);
        System.out.println("Test 2 (Cycle starts at 1): " + (res2 != null ? res2.val : "null") + " (Expected: 1)");

        // Test 3: [1], pos = -1 (no cycle) -> null
        ListNode b1 = new ListNode(1);
        ListNode res3 = solver.detectCycle(b1);
        System.out.println("Test 3 (No cycle): " + (res3 != null ? res3.val : "null") + " (Expected: null)");
    }
}
