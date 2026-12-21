package leetcode;

// LeetCode #86 - Partition List
// Difficulty: Medium (Top Interview 150)
// Problem: Given the head of a linked list and a value x, partition it such that all nodes
//          less than x come before nodes greater than or equal to x.
//          You should preserve the original relative order of the nodes in each of the two partitions.
//
// =================================================================================================
// 💡 TECHNIQUE: TWO DUMMY-HEAD BUCKETS IN-PLACE O(1) SPACE & 2-PASS COPY (KRISH'S SOLVES)
// =================================================================================================
// - Mechanics:
//     1. Pass 1: Walk `head`, append `new ListNode(tempO.val)` for every node with `val < x`.
//     2. Pass 2: Walk `head`, append `new ListNode(tempO.val)` for every node with `val >= x`.
//     3. Return `dummy.next`. (Preserves relative order cleanly; can be O(1) space with 2 dummy buckets.)
//
// Complexity:
//   - Approach 1 (In-Place Dummy Buckets): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (Two-Pass New-Node Copy): Time O(N), Space O(N).
// =================================================================================================

public class LC86_PartitionList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Optimal In-Place O(1) Space Two-Bucket Partition (Krish's Accepted Solve)
    public ListNode partition(ListNode head, int x) {
        ListNode lessHead = new ListNode(-1);
        ListNode lessTail = lessHead;
        ListNode greatHead = new ListNode(-1);
        ListNode greatTail = greatHead;

        ListNode temp = head;
        while (temp != null) {
            if (temp.val < x) {
                lessTail.next = temp;
                lessTail = lessTail.next;
            } else {
                greatTail.next = temp;
                greatTail = greatTail.next;
            }
            temp = temp.next;
        }

        greatTail.next = null;
        lessTail.next = greatHead.next;
        return lessHead.next;
    }

    // Approach 2: Two-Pass New-Node Partition (Krish's Initial Accepted Solve)
    public ListNode partitionNewNodes(ListNode head, int x) {
        ListNode dummy = new ListNode(0);
        ListNode tempN = dummy;
        ListNode tempO = head;
        while (tempO != null) {
            if (tempO.val < x) {
                tempN.next = new ListNode(tempO.val);
                tempN = tempN.next;
            }
            tempO = tempO.next;
        }
        tempO = head;
        while (tempO != null) {
            if (tempO.val >= x) {
                tempN.next = new ListNode(tempO.val);
                tempN = tempN.next;
            }
            tempO = tempO.next;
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
        LC86_PartitionList solver = new LC86_PartitionList();

        // Test 1: [1, 4, 3, 2, 5, 2], x = 3 -> [1, 2, 2, 4, 3, 5]
        System.out.println("Test 1 ([1,4,3,2,5,2], x=3): "
                + listToString(solver.partition(buildList(new int[]{1, 4, 3, 2, 5, 2}), 3))
                + " (Expected: [1, 2, 2, 4, 3, 5])");

        // Test 2: [2, 1], x = 2 -> [1, 2]
        System.out.println("Test 2 ([2,1], x=2): "
                + listToString(solver.partition(buildList(new int[]{2, 1}), 2))
                + " (Expected: [1, 2])");
    }
}
