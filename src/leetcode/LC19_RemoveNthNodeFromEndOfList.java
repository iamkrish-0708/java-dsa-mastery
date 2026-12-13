package leetcode;

// LeetCode #19 - Remove Nth Node From End of List
// Difficulty: Medium (Blind 75 / Top Interview 150)
// Problem: Given the head of a linked list, remove the nth node from the end of the list and return its head.
//
// =================================================================================================
// 💡 TECHNIQUE: TWO-PASS SIZE COUNTING & ONE-PASS GAP POINTERS (KRISH'S SOLVE - 0 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Approach 1 (Two-Pass Size Counting — Krish's Accepted Solve, 0 ms):
//        - Pass 1: Count total nodes (size).
//        - Head-Removal Guard: If size == n, the head itself must be removed -> return head.next.
//        - Pass 2: nodeIndex = size - n is the 1-based position of the predecessor node!
//          Hop (nodeIndex - 1) steps from head to land on prev, then bypass nodeToBeRemoved.
//     2. Approach 2 (One-Pass Two Pointers + Dummy Node):
//        - Create dummy -> head; start slow = dummy, fast = dummy.
//        - Advance fast by (n + 1) steps so the gap between slow and fast is n nodes.
//        - Move both together until fast == null; slow lands right before the target node!
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC19_RemoveNthNodeFromEndOfList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Two-Pass Size Counting (Krish's Accepted Solve - 0 ms Beats 100%)
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0;
        ListNode temp = head;
        while (temp != null) {
            size++;
            temp = temp.next;
        }
        if (size == n) {
            temp = head.next;
            head = temp;
            return head;
        }
        int nodeIndex = size - n;
        temp = head;
        for (int i = 1; i <= nodeIndex - 1; i++) {
            temp = temp.next;
        }
        ListNode nodeToBeRemoved = temp.next;
        temp.next = nodeToBeRemoved.next;
        nodeToBeRemoved.next = null;
        return head;
    }

    // Approach 2: One-Pass Two Pointers Without Dummy Node (Krish's Single-Pass Solve - 0 ms Beats 100%)
    public ListNode removeNthFromEndSinglePassNoDummy(ListNode head, int n) {
        ListNode fast = head;
        for (int i = 1; i <= n; i++) {
            fast = fast.next;
        }
        if (fast == null) {
            return head.next;
        }
        ListNode slow = head;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    // Approach 3: One-Pass Two Pointers with Dummy Node (0 ms Beats 100%)
    public ListNode removeNthFromEndOnePass(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy;
        ListNode fast = dummy;
        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }
        while (fast != null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    private static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " -> " : " -> null\n"));
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        LC19_RemoveNthNodeFromEndOfList solver = new LC19_RemoveNthNodeFromEndOfList();

        // Test 1: [1, 2, 3, 4, 5], n = 2 -> [1, 2, 3, 5]
        ListNode h1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        System.out.print("Test 1: ");
        printList(solver.removeNthFromEnd(h1, 2));

        // Test 2: [1], n = 1 -> null
        ListNode h2 = new ListNode(1);
        System.out.println("Test 2 (single node): " + solver.removeNthFromEnd(h2, 1) + " (Expected: null)");

        // Test 3: Single-pass without dummy
        ListNode h3 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        System.out.print("Test 3 (1-pass no dummy): ");
        printList(solver.removeNthFromEndSinglePassNoDummy(h3, 2));
    }
}
