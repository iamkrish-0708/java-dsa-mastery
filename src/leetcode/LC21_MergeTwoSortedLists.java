package leetcode;

// LeetCode #21 - Merge Two Sorted Lists
// Difficulty: Easy (Blind 75 / Top Interview 150)
// Problem: You are given the heads of two sorted linked lists list1 and list2. Merge the two
//          lists into one sorted list. The list should be made by splicing together the nodes
//          of the first two lists. Return the head of the merged linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: DUMMY NODE TWO-POINTER MERGE (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Initialize `dummy = new ListNode(0)` and `temp = dummy`.
//     2. While both `list1` and `list2` are non-null, pick the smaller value, append to `temp`,
//        and advance both `temp` and the chosen list pointer.
//     3. Drain any remaining nodes from `list1` or `list2` and return `dummy.next`.
//
// Complexity:
//   - Time Complexity: O(M + N) — Single pass through both lists.
//   - Space Complexity: O(M + N) — Allocates new ListNode copies (can be O(1) by splicing nodes).
// =================================================================================================

public class LC21_MergeTwoSortedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Two-Pointer New-Node Merge (Krish's Accepted Solve)
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode temp = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                temp.next = new ListNode(list1.val);
                temp = temp.next;
                list1 = list1.next;
            } else {
                temp.next = new ListNode(list2.val);
                temp = temp.next;
                list2 = list2.next;
            }
        }
        while (list1 != null) {
            temp.next = new ListNode(list1.val);
            temp = temp.next;
            list1 = list1.next;
        }
        while (list2 != null) {
            temp.next = new ListNode(list2.val);
            temp = temp.next;
            list2 = list2.next;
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
        LC21_MergeTwoSortedLists solver = new LC21_MergeTwoSortedLists();

        // Test 1: [1, 2, 4] + [1, 3, 4] -> [1, 1, 2, 3, 4, 4]
        System.out.println("Test 1: " + listToString(solver.mergeTwoLists(
                buildList(new int[]{1, 2, 4}), buildList(new int[]{1, 3, 4})))
                + " (Expected: [1, 1, 2, 3, 4, 4])");

        // Test 2: [] + [] -> []
        System.out.println("Test 2: " + listToString(solver.mergeTwoLists(
                buildList(new int[]{}), buildList(new int[]{})))
                + " (Expected: [])");

        // Test 3: [] + [0] -> [0]
        System.out.println("Test 3: " + listToString(solver.mergeTwoLists(
                buildList(new int[]{}), buildList(new int[]{0})))
                + " (Expected: [0])");
    }
}
