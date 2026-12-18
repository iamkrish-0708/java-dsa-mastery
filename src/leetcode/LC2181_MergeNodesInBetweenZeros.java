package leetcode;

// LeetCode #2181 - Merge Nodes in Between Zeros
// Difficulty: Medium
// Problem: You are given the head of a linked list, which contains a series of integers separated
//          by 0's. The beginning and end of the linked list will have Node.val == 0.
//          For every two consecutive 0's, merge all the nodes lying in between them into a single
//          node whose value is the sum of all the merged nodes. The modified list should not
//          contain any 0's. Return the head of the modified linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: DO-WHILE SEGMENT SUMMATION WITH DUMMY NODE (KRISH'S INDEPENDENT SOLVE - 8 ms)
// =================================================================================================
// - Mechanics:
//     1. Start `temp = head` (guaranteed to be 0) and loop `while (temp.next != null)`.
//     2. Use a `do { sum += temp.val; temp = temp.next; } while (temp.val != 0);` loop to
//        accumulate each segment between two 0's; when it stops, `temp` is sitting on the next 0.
//     3. Append `new ListNode(sum)` to `tempH` and advance `tempH`.
//     4. When `temp` reaches the final trailing 0, `temp.next == null` terminates the outer loop.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the linked list.
//   - Space Complexity: O(K) for K output nodes (or O(1) if reusing existing 0/segment nodes).
// =================================================================================================

public class LC2181_MergeNodesInBetweenZeros {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Do-While Segment Summation (Krish's Independent Accepted Solve - 8 ms)
    public ListNode mergeNodes(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode tempH = dummy;
        ListNode temp = head;
        while (temp.next != null) {
            if (temp.val == 0) {
                int sum = 0;
                do {
                    sum += temp.val;
                    temp = temp.next;
                } while (temp.val != 0);
                ListNode newNode = new ListNode(sum);
                tempH.next = newNode;
                tempH = newNode;
            }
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
        LC2181_MergeNodesInBetweenZeros solver = new LC2181_MergeNodesInBetweenZeros();

        // Test 1: [0, 3, 1, 0, 4, 5, 2, 0] -> [4, 11]
        ListNode t1 = buildList(new int[]{0, 3, 1, 0, 4, 5, 2, 0});
        System.out.println("Test 1 [0,3,1,0,4,5,2,0]: " + listToString(solver.mergeNodes(t1)) + " (Expected: [4, 11])");

        // Test 2: [0, 1, 0, 3, 0, 2, 2, 0] -> [1, 3, 4]
        ListNode t2 = buildList(new int[]{0, 1, 0, 3, 0, 2, 2, 0});
        System.out.println("Test 2 [0,1,0,3,0,2,2,0]: " + listToString(solver.mergeNodes(t2)) + " (Expected: [1, 3, 4])");
    }
}
