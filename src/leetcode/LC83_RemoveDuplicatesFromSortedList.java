package leetcode;

import java.util.HashSet;
import java.util.Set;

// LeetCode #83 - Remove Duplicates from Sorted List
// Difficulty: Easy
// Problem: Given the head of a sorted linked list, delete all duplicates such that each element
//          appears only once. Return the linked list sorted as well.
//
// =================================================================================================
// 💡 TECHNIQUE: ADJACENT POINTER SKIPPING — O(1) SPACE (KRISH'S SOLVE)
// =================================================================================================
// - Because the list is sorted, any duplicate values are guaranteed to be adjacent.
// - Mechanics & Edge-Case Guard:
//     1. Start current = head and loop while (current != null && current.next != null).
//        - Guarding current.next != null prevents NullPointerException on the last node.
//     2. If current.val == current.next.val:
//        - Unlink duplicate: current.next = duplicate.next; duplicate.next = null;
//        - Stay on current (do NOT advance!) in case there are 3+ consecutive duplicates.
//     3. Else advance current = current.next.
//
// Complexity:
//   - Approach 1 (Adjacent Pointer): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (HashSet Brute Force): Time O(N), Space O(N) — also works on unsorted lists.
// =================================================================================================

public class LC83_RemoveDuplicatesFromSortedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Optimal O(1) Space for Sorted List (Krish's Accepted Solve)
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current = head;
        while (current != null && current.next != null) {
            if (current.val == current.next.val) {
                ListNode duplicate = current.next;
                current.next = duplicate.next;
                duplicate.next = null;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // Approach 2: Brute Force using HashSet<Integer> (Krish's Solve - works on unsorted lists too)
    public ListNode deleteDuplicatesBruteForce(ListNode head) {
        Set<Integer> seen = new HashSet<>();
        ListNode temp = head;
        ListNode prev = null;
        while (temp != null) {
            if (seen.add(temp.val)) {
                prev = temp;
                temp = temp.next;
            } else {
                ListNode forward = temp.next;
                temp.next = null;
                prev.next = forward;
                temp = forward;
            }
        }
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
        LC83_RemoveDuplicatesFromSortedList solver = new LC83_RemoveDuplicatesFromSortedList();

        // Test 1: [1, 1, 2] -> [1, 2]
        ListNode t1 = buildList(new int[]{1, 1, 2});
        System.out.println("Test 1 [1,1,2]: " + listToString(solver.deleteDuplicates(t1)) + " (Expected: [1, 2])");

        // Test 2: [1, 1, 2, 3, 3] -> [1, 2, 3]
        ListNode t2 = buildList(new int[]{1, 1, 2, 3, 3});
        System.out.println("Test 2 [1,1,2,3,3]: " + listToString(solver.deleteDuplicates(t2)) + " (Expected: [1, 2, 3])");

        // Test 3: [1, 1, 1] -> [1]
        ListNode t3 = buildList(new int[]{1, 1, 1});
        System.out.println("Test 3 [1,1,1]: " + listToString(solver.deleteDuplicates(t3)) + " (Expected: [1])");

        // Test 4: Brute force on [1, 1, 2, 3, 3] -> [1, 2, 3]
        ListNode t4 = buildList(new int[]{1, 1, 2, 3, 3});
        System.out.println("Test 4 BruteForce [1,1,2,3,3]: " + listToString(solver.deleteDuplicatesBruteForce(t4)) + " (Expected: [1, 2, 3])");
    }
}
