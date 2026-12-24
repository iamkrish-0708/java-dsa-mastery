package leetcode;

// LeetCode #143 - Reorder List
// Difficulty: Medium (Blind 75)
// Problem: You are given the head of a singly linked list: L0 -> L1 -> ... -> Ln-1 -> Ln.
//          Reorder the list to be on the following form: L0 -> Ln -> L1 -> Ln-1 -> L2 -> Ln-2 -> ...
//          You may not modify the values in the list's nodes. Only nodes themselves may be changed.
//
// =================================================================================================
// 💡 TECHNIQUE: MIDDLE SPLIT (MID.NEXT = NULL) + REVERSE 2ND HALF + INTERLEAVE (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics & Key Cut Guard:
//     1. Advance `mid` by `size / 2` steps (lands on exact middle for odd N, 2nd middle for even N).
//     2. Reverse `mid.next` into `p2`, and CUT `mid.next = null` so the two halves don't form a cycle!
//     3. Interleave `p1 = head` and `p2` while `p2 != null` (`prev.next = forward; forward.next = p1;`).
//
// Complexity:
//   - Time Complexity: O(N) — Size + split + reverse + interleave.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC143_ReorderList {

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

    static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }

    // Krish's Accepted Solve
    public void reorderList(ListNode head) {
        if (head.next == null) {
            return;
        }
        ListNode mid = head;
        int size = getSize(head);
        for (int i = 1; i <= (size / 2); i++) {
            mid = mid.next;
        }
        ListNode p2 = reverse(mid.next);
        mid.next = null;
        ListNode p1 = head;
        while (p2 != null) {
            ListNode prev = p1;
            ListNode forward = p2;
            p1 = p1.next;
            p2 = p2.next;
            prev.next = forward;
            forward.next = p1;
        }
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
        LC143_ReorderList solver = new LC143_ReorderList();

        // Test 1 (Even): [1, 2, 3, 4] -> [1, 4, 2, 3]
        ListNode t1 = buildList(new int[]{1, 2, 3, 4});
        solver.reorderList(t1);
        System.out.println("Test 1 [1,2,3,4]: " + listToString(t1) + " (Expected: [1, 4, 2, 3])");

        // Test 2 (Odd): [1, 2, 3, 4, 5] -> [1, 5, 2, 4, 3]
        ListNode t2 = buildList(new int[]{1, 2, 3, 4, 5});
        solver.reorderList(t2);
        System.out.println("Test 2 [1,2,3,4,5]: " + listToString(t2) + " (Expected: [1, 5, 2, 4, 3])");

        // Test 3 (Even 6): [1, 2, 3, 4, 5, 6] -> [1, 6, 2, 5, 3, 4]
        ListNode t3 = buildList(new int[]{1, 2, 3, 4, 5, 6});
        solver.reorderList(t3);
        System.out.println("Test 3 [1,2,3,4,5,6]: " + listToString(t3) + " (Expected: [1, 6, 2, 5, 3, 4])");
    }
}
