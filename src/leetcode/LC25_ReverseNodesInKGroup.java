package leetcode;

// LeetCode #25 - Reverse Nodes in k-Group
// Difficulty: Hard (Top Interview 150)
// Problem: Given the head of a linked list, reverse the nodes of the list k at a time, and
//          return the modified list. If the number of nodes is not a multiple of k then left-out
//          nodes, in the end, should remain as it is.
//
// =================================================================================================
// 💡 TECHNIQUE: IN-PLACE K-GROUP ISOLATE, REVERSE & STITCH (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Use `dummy = new ListNode(-1)` and `newList = dummy` to build the stitched result.
//     2. From `tempHead = temp`, advance `k - 1` steps (`while (len != k)`). If `temp.next == null`
//        before reaching `k`, fewer than `k` nodes remain -> attach `newList.next = tempHead` as-is.
//     3. Save `nextGroup = tempTail.next` BEFORE cutting `tempTail.next = null`!
//     4. Reverse the isolated `[tempHead..tempTail]` group, attach `newList.next = tempTail`,
//        advance `newList = tempHead` (now group tail), and set `temp = nextGroup`.
//
// Complexity:
//   - Time Complexity: O(N) — Each node is visited at most twice (measure + reverse).
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC25_ReverseNodesInKGroup {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    static void reverse(ListNode head, ListNode tail) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
    }

    // Krish's Accepted Solve (0 ms Beats 100%)
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        ListNode newList = dummy;
        ListNode temp = head;
        while (temp != null) {
            ListNode tempHead = temp;
            int len = 1;
            while (len != k) {
                if (len < k && temp.next == null) {
                    newList.next = tempHead;
                    return dummy.next;
                }
                temp = temp.next;
                len++;
            }
            ListNode tempTail = temp;
            ListNode nextGroup = tempTail.next;
            tempTail.next = null;
            reverse(tempHead, tempTail);
            newList.next = tempTail;
            newList = tempHead;
            temp = nextGroup;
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
        LC25_ReverseNodesInKGroup solver = new LC25_ReverseNodesInKGroup();

        // Test 1: [1, 2, 3, 4, 5], k = 2 -> [2, 1, 4, 3, 5]
        System.out.println("Test 1 ([1,2,3,4,5], k=2): "
                + listToString(solver.reverseKGroup(buildList(new int[]{1, 2, 3, 4, 5}), 2))
                + " (Expected: [2, 1, 4, 3, 5])");

        // Test 2: [1, 2, 3, 4, 5], k = 3 -> [3, 2, 1, 4, 5]
        System.out.println("Test 2 ([1,2,3,4,5], k=3): "
                + listToString(solver.reverseKGroup(buildList(new int[]{1, 2, 3, 4, 5}), 3))
                + " (Expected: [3, 2, 1, 4, 5])");

        // Test 3: [1, 2], k = 2 -> [2, 1]
        System.out.println("Test 3 ([1,2], k=2): "
                + listToString(solver.reverseKGroup(buildList(new int[]{1, 2}), 2))
                + " (Expected: [2, 1])");
    }
}
