package leetcode;

// LeetCode #328 - Odd Even Linked List
// Difficulty: Medium
// Problem: Given the head of a singly linked list, group all the nodes with odd indices together
//          followed by the nodes with even indices, and return the reordered list.
//          The first node is considered odd, and the second node is even, and so on (1-indexed).
//
// =================================================================================================
// 💡 TECHNIQUE: IN-PLACE ODD/EVEN CHAINING — O(1) SPACE (KRISH'S OPTIMAL SOLVE) & 2-PASS COPY (1 ms)
// =================================================================================================
// - Key Learning (Mutation vs. Copying):
//     - Reusing original `ListNode` objects (`tempNew.next = tempOld`) while still needing Pass 2
//       over `head` mutates `head`'s `.next` links mid-traversal and introduces cycles (TLE).
//     - Creating fresh `new ListNode(tempOld.val)` copies keeps `head` completely intact for
//       Pass 2 (even positions) and guarantees a clean null-terminated output list.
//
// Complexity:
//   - Approach 1 (In-Place Odd/Even Chaining): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (Two-Pass New-Node Copy): Time O(N), Space O(N).
// =================================================================================================

public class LC328_OddEvenLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach 1: Optimal In-Place O(1) Space Odd/Even Tail Chaining (Krish's Accepted Solve)
    public ListNode oddEvenList(ListNode head) {
        // node count less or equal to 2
        if (head == null || head.next == null || head.next.next == null) {
            return head;
        }
        // node count greater or equal to 3
        ListNode oddHead = head;
        ListNode oddTail = head;
        ListNode evenHead = head.next;
        ListNode evenTail = head.next;
        while (evenTail != null && evenTail.next != null) {
            oddTail.next = evenTail.next;
            oddTail = evenTail.next;

            evenTail.next = oddTail.next;
            evenTail = oddTail.next;
        }
        oddTail.next = evenHead;
        return oddHead;
    }

    // Approach 2: Two-Pass New-Node Copy Brute Force (Krish's Initial Accepted Solve - 1 ms)
    public ListNode oddEvenListBruteForce(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode tempNew = dummy;
        ListNode tempOld = head;
        int pos = 1;
        while (tempOld != null) {
            if ((pos & 1) != 0) {
                ListNode temp = new ListNode(tempOld.val);
                tempNew.next = temp;
                tempNew = tempNew.next;
            }
            tempOld = tempOld.next;
            pos++;
        }
        tempOld = head;
        pos = 1;
        while (tempOld != null) {
            if ((pos & 1) == 0) {
                ListNode temp = new ListNode(tempOld.val);
                tempNew.next = temp;
                tempNew = tempNew.next;
            }
            tempOld = tempOld.next;
            pos++;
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
        LC328_OddEvenLinkedList solver = new LC328_OddEvenLinkedList();

        // Test 1: [1, 2, 3, 4, 5] -> [1, 3, 5, 2, 4]
        ListNode t1 = buildList(new int[]{1, 2, 3, 4, 5});
        System.out.println("Test 1 [1,2,3,4,5]: " + listToString(solver.oddEvenList(t1)) + " (Expected: [1, 3, 5, 2, 4])");

        // Test 2: [2, 1, 3, 5, 6, 4, 7] -> [2, 3, 6, 7, 1, 5, 4]
        ListNode t2 = buildList(new int[]{2, 1, 3, 5, 6, 4, 7});
        System.out.println("Test 2 [2,1,3,5,6,4,7]: " + listToString(solver.oddEvenList(t2)) + " (Expected: [2, 3, 6, 7, 1, 5, 4])");

        // Test 3: [] -> []
        ListNode t3 = buildList(new int[]{});
        System.out.println("Test 3 []: " + listToString(solver.oddEvenList(t3)) + " (Expected: [])");

        // Test 4: [1] -> [1]
        ListNode t4 = buildList(new int[]{1});
        System.out.println("Test 4 [1]: " + listToString(solver.oddEvenList(t4)) + " (Expected: [1])");
    }
}
