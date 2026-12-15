package leetcode;

import java.util.HashSet;
import java.util.Set;

// LeetCode #141 - Linked List Cycle
// Difficulty: Easy (Blind 75 / Top Interview 150)
// Problem: Given head, the head of a linked list, determine if the linked list has a cycle in it.
//          There is a cycle in a linked list if there is some node in the list that can be reached
//          again by continuously following the next pointer.
//
// =================================================================================================
// 💡 TECHNIQUE: FLOYD'S CYCLE DETECTION — SLOW & FAST POINTERS (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics & Key Ordering Insight:
//     1. Initialize slow = head and fast = head.
//     2. Loop while (fast != null && fast.next != null):
//        - IMPORTANT: Advance pointers FIRST (slow = slow.next; fast = fast.next.next;),
//          THEN check (slow == fast)! Checking before advancing triggers a false positive
//          on iteration 1 since both start at head.
//     3. If a cycle exists, fast closes the gap by 1 step per iteration and must meet slow -> return true.
//     4. If fast hits null, no cycle exists -> return false.
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space — Two pointer references only.
// =================================================================================================

public class LC141_LinkedListCycle {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Approach 1: Floyd's Slow & Fast Pointers (Krish's Accepted Solve - 0 ms Beats 100%)
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // Approach 2: Brute Force using HashSet<ListNode> (Krish's Accepted Solve - 6 ms)
    public boolean hasCycleBruteForce(ListNode head) {
        Set<ListNode> seen = new HashSet<>();
        ListNode temp = head;
        while (temp != null) {
            if (seen.add(temp)) {
                temp = temp.next;
            } else {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LC141_LinkedListCycle solver = new LC141_LinkedListCycle();

        // Test 1: Cycle [3 -> 2 -> 0 -> -4 -> back to 2] -> true
        ListNode a1 = new ListNode(3);
        ListNode a2 = new ListNode(2);
        ListNode a3 = new ListNode(0);
        ListNode a4 = new ListNode(-4);
        a1.next = a2;
        a2.next = a3;
        a3.next = a4;
        a4.next = a2;
        System.out.println("Test 1 (Cycle): " + solver.hasCycle(a1) + " (Expected: true)");
        System.out.println("Test 1 BruteForce (Cycle): " + solver.hasCycleBruteForce(a1) + " (Expected: true)");

        // Test 2: Acyclic [1 -> 2 -> null] -> false
        ListNode b1 = new ListNode(1);
        b1.next = new ListNode(2);
        System.out.println("Test 2 (No Cycle): " + solver.hasCycle(b1) + " (Expected: false)");
        System.out.println("Test 2 BruteForce (No Cycle): " + solver.hasCycleBruteForce(b1) + " (Expected: false)");
    }
}
