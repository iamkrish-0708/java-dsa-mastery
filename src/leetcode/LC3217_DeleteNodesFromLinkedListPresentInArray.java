package leetcode;

import java.util.HashSet;

// LeetCode #3217 - Delete Nodes From Linked List Present in Array
// Difficulty: Medium
// Problem: You are given an array of integers nums and the head of a linked list. Return the
//          head of the modified linked list after removing all nodes from the linked list that
//          have a value that exists in nums.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHSET LOOKUP + DUMMY NODE IN-PLACE UNLINKING (KRISH'S SOLVE - 20 ms)
// =================================================================================================
// - Mechanics:
//     1. Insert all values from `nums` into a `HashSet<Integer>` for O(1) membership checks.
//     2. Initialize `dummy = new ListNode(-1, head)`, `prev = dummy`, `curr = head`.
//     3. Walk `curr != null`: if `remove.contains(curr.val)`, unlink via `prev.next = curr.next`
//        (keep `prev` anchored); else advance `prev = curr`. Always advance `curr = curr.next`.
//
// Complexity:
//   - Time Complexity: O(M + N) — Build set of size M + single pass over N nodes.
//   - Space Complexity: O(M) — HashSet storing values from nums.
// =================================================================================================

public class LC3217_DeleteNodesFromLinkedListPresentInArray {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Krish's Accepted Solve (20 ms)
    public ListNode modifiedList(int[] nums, ListNode head) {
        HashSet<Integer> remove = new HashSet<>();
        for (int n : nums) {
            remove.add(n);
        }
        ListNode dummy = new ListNode(-1, head);
        ListNode prev = dummy;
        ListNode curr = head;
        while (curr != null) {
            if (remove.contains(curr.val)) {
                prev.next = curr.next;
                curr = curr.next;
            } else {
                prev = curr;
                curr = curr.next;
            }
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
        LC3217_DeleteNodesFromLinkedListPresentInArray solver =
                new LC3217_DeleteNodesFromLinkedListPresentInArray();

        // Test 1: nums = [1, 2, 3], head = [1, 2, 3, 4, 5] -> [4, 5]
        System.out.println("Test 1: " + listToString(solver.modifiedList(
                new int[]{1, 2, 3}, buildList(new int[]{1, 2, 3, 4, 5}))) + " (Expected: [4, 5])");

        // Test 2: nums = [1], head = [1, 2, 1, 2, 1, 2] -> [2, 2, 2]
        System.out.println("Test 2: " + listToString(solver.modifiedList(
                new int[]{1}, buildList(new int[]{1, 2, 1, 2, 1, 2}))) + " (Expected: [2, 2, 2])");
    }
}
