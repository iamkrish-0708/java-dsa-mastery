package leetcode;

// LeetCode #82 - Remove Duplicates from Sorted List II
// Difficulty: Medium
// Problem: Given the head of a sorted linked list, delete all nodes that have duplicate numbers,
//          leaving only distinct numbers from the original list. Return the linked list sorted as well.
//
// =================================================================================================
// 💡 TECHNIQUE: DUMMY NODE + PREV/CURR BLOCK SKIPPING (KRISH'S SOLVE - REVISIT FOR TESTS!)
// =================================================================================================
// - Two Rules to Remember Under Exam/Interview Pressure:
//     1. Use `dummy = new ListNode(0, head)` and `prev = dummy` so even if `head` itself is part
//        of a duplicate block (e.g. [1, 1, 2]), `dummy.next` automatically tracks the new head.
//     2. Only advance `prev = prev.next` in the `else` branch (when `curr` is confirmed unique).
//        After skipping a duplicate block (`prev.next = curr.next`), DO NOT advance `prev` yet —
//        the very next node (`curr.next`) might be the start of another duplicate block!
//
// Complexity:
//   - Time Complexity: O(N) — Each node is visited at most once.
//   - Space Complexity: O(1) Auxiliary Space — Dummy + two pointers.
// =================================================================================================

public class LC82_RemoveDuplicatesFromSortedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public ListNode deleteDuplicates(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr = head;
        while (curr != null) {
            if (curr.next != null && curr.val == curr.next.val) {
                while (curr.next != null && curr.val == curr.next.val) {
                    curr = curr.next;
                }
                prev.next = curr.next;
            } else {
                prev = prev.next;
            }
            curr = curr.next;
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
        LC82_RemoveDuplicatesFromSortedListII solver = new LC82_RemoveDuplicatesFromSortedListII();

        // Test 1: [1, 2, 3, 3, 4, 4, 5] -> [1, 2, 5]
        ListNode t1 = buildList(new int[]{1, 2, 3, 3, 4, 4, 5});
        System.out.println("Test 1 [1,2,3,3,4,4,5]: " + listToString(solver.deleteDuplicates(t1)) + " (Expected: [1, 2, 5])");

        // Test 2: [1, 1, 1, 2, 3] -> [2, 3]
        ListNode t2 = buildList(new int[]{1, 1, 1, 2, 3});
        System.out.println("Test 2 [1,1,1,2,3]: " + listToString(solver.deleteDuplicates(t2)) + " (Expected: [2, 3])");

        // Test 3: [1, 1] -> []
        ListNode t3 = buildList(new int[]{1, 1});
        System.out.println("Test 3 [1,1]: " + listToString(solver.deleteDuplicates(t3)) + " (Expected: [])");

        // Test 4: [1, 2, 2] -> [1]
        ListNode t4 = buildList(new int[]{1, 2, 2});
        System.out.println("Test 4 [1,2,2]: " + listToString(solver.deleteDuplicates(t4)) + " (Expected: [1])");
    }
}
