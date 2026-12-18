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
// 💡 TECHNIQUE: IN-PLACE READ/WRITE POINTERS — O(1) SPACE (KRISH'S OPTIMAL SOLVE) & DO-WHILE COPY (8 ms)
// =================================================================================================
// - Mechanics:
//     1. Start `temp = head` (guaranteed to be 0) and loop `while (temp.next != null)`.
//     2. Use a `do { sum += temp.val; temp = temp.next; } while (temp.val != 0);` loop to
//        accumulate each segment between two 0's; when it stops, `temp` is sitting on the next 0.
//     3. Append `new ListNode(sum)` to `tempH` and advance `tempH`.
//     4. When `temp` reaches the final trailing 0, `temp.next == null` terminates the outer loop.
//
// Complexity:
//   - Approach 1 (In-Place Read/Write): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (Do-While New-Node Copy): Time O(N), Space O(K) Output Space.
// =================================================================================================

public class LC2181_MergeNodesInBetweenZeros {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Optimal In-Place O(1) Space Read/Write Pointers (Krish's Lecture 89 Solve)
    public ListNode mergeNodes(ListNode head) {
        ListNode write = head;
        ListNode read = head.next;
        while (read != null) {
            int sum = 0;
            while (read.val != 0) {
                sum += read.val;
                read = read.next;
            }
            write.val = sum;
            write.next = read.next;
            read = read.next;
            write = write.next;
        }
        return head;
    }

    // Approach 2: Do-While Segment Summation (Krish's Independent Pre-Lecture Solve - 8 ms)
    public ListNode mergeNodesNewList(ListNode head) {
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
