package leetcode;

// LeetCode #725 - Split Linked List in Parts
// Difficulty: Medium
// Problem: Given the head of a singly linked list and an integer k, split the linked list into
//          k consecutive linked list parts. The length of each part should be as equal as possible:
//          no two parts should have a size differing by more than one. Earlier parts should have
//          a size >= later parts.
//
// =================================================================================================
// 💡 TECHNIQUE: QUOTIENT/REMAINDER PART SIZING + IN-PLACE SPLITTING (KRISH'S SOLVE - 0 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Compute `size = getSize(head)`.
//     2. If `k > size`, place 1 node per part while `head != null` and `null` for remaining slots.
//     3. Otherwise, `partLength = size / k` and `remainder = size % k`:
//        - Build each part of `partLength` nodes in-place (`temp.next = head`).
//        - If `remainder > 0`, attach 1 extra node to the current part and decrement `remainder`.
//        - Sever the part cleanly with `temp.next = null` and store `dummy.next` in `parts[i]`.
//
// Complexity:
//   - Time Complexity: O(N + k) — Linear traversal plus initializing k output slots.
//   - Space Complexity: O(k) for the output array (O(1) extra auxiliary space for k <= size).
// =================================================================================================

public class LC725_SplitLinkedListInParts {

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

    // Krish's Accepted Solve (0 ms Beats 100%)
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] parts = new ListNode[k];
        int size = getSize(head);
        if (k > size) {
            for (int i = 0; i < k; i++) {
                if (head != null) {
                    ListNode newNode = new ListNode(head.val);
                    parts[i] = newNode;
                    head = head.next;
                } else {
                    parts[i] = null;
                }
            }
            return parts;
        }
        int partLength = size / k;
        int remainder = size % k;
        for (int i = 0; i < k; i++) {
            ListNode dummy = new ListNode(-1);
            ListNode temp = dummy;
            int len = 0;
            while (len != partLength) {
                temp.next = head;
                head = head.next;
                temp = temp.next;
                len++;
            }
            if (remainder != 0) {
                temp.next = head;
                head = head.next;
                temp = temp.next;
                remainder--;
            }
            temp.next = null;
            parts[i] = dummy.next;
        }
        return parts;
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

    // [added] Helper to format parts array for printing
    private static String partsToString(ListNode[] parts) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < parts.length; i++) {
            sb.append("[");
            ListNode curr = parts[i];
            while (curr != null) {
                sb.append(curr.val);
                if (curr.next != null) sb.append(", ");
                curr = curr.next;
            }
            sb.append("]");
            if (i < parts.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        LC725_SplitLinkedListInParts solver = new LC725_SplitLinkedListInParts();

        // Test 1: [1..10], k = 3 -> [[1,2,3,4], [5,6,7], [8,9,10]]
        System.out.println("Test 1 ([1..10], k=3): "
                + partsToString(solver.splitListToParts(buildList(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}), 3)));

        // Test 2: [1,2,3], k = 5 -> [[1], [2], [3], [], []]
        System.out.println("Test 2 ([1,2,3], k=5): "
                + partsToString(solver.splitListToParts(buildList(new int[]{1, 2, 3}), 5)));
    }
}
