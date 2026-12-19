package leetcode;

// LeetCode #61 - Rotate List
// Difficulty: Medium (Top Interview 150)
// Problem: Given the head of a linked list, rotate the list to the right by k places.
//
// =================================================================================================
// 💡 TECHNIQUE: CIRCULAR-CUT (0 ms ⚡) / SPLIT & REATTACH (1 ms) / BRUTE FORCE (1 ms)
// =================================================================================================
// - Mechanics:
//     1. Guard `head == null || head.next == null`.
//     2. Compute `size = getSize(head)` (start `size = 0` with `while (head != null)`!) and
//        reduce `rotations = k % size`.
//     3. Repeat `rotations` times: walk to second-to-last node `prev`, grab tail `curr = prev.next`,
//        attach `curr.next = head`, break `prev.next = null`, and update `head = curr`.
//
// Complexity:
//   - Approach 1 (O(N) Split & Reattach): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (Tail-to-Head Brute Force): Time O(N * (k % N)) / O(N^2) worst case, Space O(1).
// =================================================================================================

public class LC61_RotateList {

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

    // Approach 1: Circular List -> Cut at newTail (Krish's Lecture 92 Solve - 0 ms Beats 100%)
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int size = getSize(head);
        int rotations = k % size;
        if (rotations == 0) {
            return head;
        }
        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head;

        ListNode newTail = head;
        for (int i = 1; i <= size - rotations - 1; i++) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Approach 2: Optimal O(N) Split & Reattach (Krish's Pre-Lecture Solve - 1 ms)
    public ListNode rotateRightSplit(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int size = getSize(head);
        int rotations = k % size;
        if (rotations == 0) {
            return head;
        }
        ListNode newTail = head;
        for (int i = 1; i <= size - rotations - 1; i++) {
            newTail = newTail.next;
        }
        ListNode newHead = newTail.next;
        newTail.next = null;

        ListNode oldTail = newHead;
        while (oldTail.next != null) {
            oldTail = oldTail.next;
        }
        oldTail.next = head;

        return newHead;
    }

    // Approach 3: Step-by-Step Tail-to-Head Rotation (Krish's Initial Brute Force - 1 ms)
    public ListNode rotateRightBruteForce(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        int size = getSize(head);
        int rotations = k % size;
        while (rotations != 0) {
            ListNode temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            ListNode prev = temp;
            ListNode curr = temp.next;
            curr.next = head;
            prev.next = null;
            head = curr;
            rotations--;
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
        LC61_RotateList solver = new LC61_RotateList();

        // Test 1: [1, 2, 3, 4, 5], k = 2 -> [4, 5, 1, 2, 3]
        System.out.println("Test 1 ([1,2,3,4,5], k=2): " + listToString(solver.rotateRight(buildList(new int[]{1, 2, 3, 4, 5}), 2))
                + " (Expected: [4, 5, 1, 2, 3])");

        // Test 2: [0, 1, 2], k = 4 -> [2, 0, 1]
        System.out.println("Test 2 ([0,1,2], k=4): " + listToString(solver.rotateRight(buildList(new int[]{0, 1, 2}), 4))
                + " (Expected: [2, 0, 1])");

        // Test 3: [], k = 0 -> []
        System.out.println("Test 3 ([], k=0): " + listToString(solver.rotateRight(buildList(new int[]{}), 0))
                + " (Expected: [])");

        // Test 4: [1], k = 1 -> [1]
        System.out.println("Test 4 ([1], k=1): " + listToString(solver.rotateRight(buildList(new int[]{1}), 1))
                + " (Expected: [1])");
    }
}
