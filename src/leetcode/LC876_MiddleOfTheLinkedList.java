package leetcode;

// LeetCode #876 - Middle of the Linked List
// Difficulty: Easy
// Problem: Given the head of a singly linked list, return the middle node of the linked list.
//          If there are two middle nodes, return the second middle node.
//
// =================================================================================================
// 💡 TECHNIQUE: TWO-PASS LENGTH COUNTING & SLOW-FAST POINTERS (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Approach 1 (Two-Pass Size Counting — Krish's Accepted Solve, 0 ms Beats 100%):
//        - Pass 1: Traverse from head to null counting exact size (starting from size = 0).
//        - Compute 1-based middle position: mid = (size / 2) + 1 (works uniformly for both odd & even!).
//        - Pass 2: Advance temp (mid - 1) steps from head and return temp.
//     2. Approach 2 (One-Pass Slow & Fast Pointers — Tortoise & Hare):
//        - Initialize slow = head, fast = head.
//        - While fast != null && fast.next != null:
//            slow = slow.next;
//            fast = fast.next.next;
//        - When fast reaches the end, slow sits squarely on the middle (second middle for even length)!
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space across both approaches.
// =================================================================================================

public class LC876_MiddleOfTheLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // Approach 1: Two-Pass Length Counting (Krish's Accepted Solve - 0 ms Beats 100%)
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int size = 0;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        int mid = (size / 2) + 1;
        temp = head;
        for (int i = 1; i <= mid - 1; i++) {
            temp = temp.next;
        }
        return temp;
    }

    // Approach 2: One-Pass Slow & Fast Pointers (0 ms Beats 100%)
    public ListNode middleNodeTwoPointers(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        LC876_MiddleOfTheLinkedList solver = new LC876_MiddleOfTheLinkedList();

        // Test 1: [1, 2, 3, 4, 5] -> 3
        ListNode h1 = new ListNode(1);
        h1.next = new ListNode(2);
        h1.next.next = new ListNode(3);
        h1.next.next.next = new ListNode(4);
        h1.next.next.next.next = new ListNode(5);
        System.out.println("Test 1 (Odd):  " + solver.middleNode(h1).val + " (Expected: 3)");
        System.out.println("Test 1 Slow/Fast: " + solver.middleNodeTwoPointers(h1).val + " (Expected: 3)");

        // Test 2: [1, 2, 3, 4, 5, 6] -> 4
        h1.next.next.next.next.next = new ListNode(6);
        System.out.println("Test 2 (Even): " + solver.middleNode(h1).val + " (Expected: 4)");
        System.out.println("Test 2 Slow/Fast: " + solver.middleNodeTwoPointers(h1).val + " (Expected: 4)");
    }
}
