package leetcode;

// LeetCode #92 - Reverse Linked List II
// Difficulty: Medium (Top Interview 150)
// Problem: Given the head of a singly linked list and two integers left and right where
//          left <= right, reverse the nodes of the list from position left to position right,
//          and return the reversed list.
//
// =================================================================================================
// 💡 TECHNIQUE: DUMMY NODE + ISOLATE SUBLIST + REVERSE & STITCH (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Start `dummy = new ListNode(0, head)` at `index = 0` so `left == 1` has a valid `leftPrev`.
//     2. Record `leftPrev = temp` and `leftNode = temp.next` at `index == left - 1`.
//     3. Stop at `index == right` (`rightNode = temp`), save `rightEnd = rightNode.next`, sever
//        `rightNode.next = null`, and stitch `leftPrev.next = reverse(leftNode); leftNode.next = rightEnd;`.
//
// Complexity:
//   - Time Complexity: O(N) — Linear traversal (sublist [left..right] is traversed + reversed).
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC92_ReverseLinkedListII {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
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

    // Krish's Accepted Solve (O(N) Time, O(1) Space)
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode temp = dummy;
        int index = 0;

        ListNode leftPrev = null;
        ListNode leftNode = null;

        while (index <= right) {
            if (index == left - 1) {
                leftPrev = temp;
                leftNode = temp.next;
            }
            if (index == right) {
                ListNode rightNode = temp;
                ListNode rightEnd = rightNode.next;
                rightNode.next = null;
                leftPrev.next = reverse(leftNode);
                leftNode.next = rightEnd;
                break;
            }
            temp = temp.next;
            index++;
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
        LC92_ReverseLinkedListII solver = new LC92_ReverseLinkedListII();

        // Test 1: [1, 2, 3, 4, 5], left = 2, right = 4 -> [1, 4, 3, 2, 5]
        System.out.println("Test 1 ([1,2,3,4,5], 2..4): "
                + listToString(solver.reverseBetween(buildList(new int[]{1, 2, 3, 4, 5}), 2, 4))
                + " (Expected: [1, 4, 3, 2, 5])");

        // Test 2: [5], left = 1, right = 1 -> [5]
        System.out.println("Test 2 ([5], 1..1): "
                + listToString(solver.reverseBetween(buildList(new int[]{5}), 1, 1))
                + " (Expected: [5])");

        // Test 3: [3, 5], left = 1, right = 2 -> [5, 3]
        System.out.println("Test 3 ([3,5], 1..2): "
                + listToString(solver.reverseBetween(buildList(new int[]{3, 5}), 1, 2))
                + " (Expected: [5, 3])");
    }
}
