package gfg;

// GeeksforGeeks - Reverse a Linked List in groups of given size (Lecture 100)
// Difficulty: Medium
// Problem: Given the head of a linked list, reverse the nodes of the list k at a time, and
//          return the modified list. Unlike LeetCode #25, if the remaining nodes at the end are
//          fewer than k, reverse those remaining nodes as well.
//
// =================================================================================================
// 💡 TECHNIQUE: IN-PLACE K-GROUP REVERSE INCLUDING TRAILING < K GROUP (KRISH'S SOLVE)
// =================================================================================================
// - Key Difference vs LC #25:
//     - In the `if (len < k && temp.next == null)` tail-group case, reverse `[tempHead..tempTail]`
//       and attach `newList.next = tempTail` instead of leaving the partial tail unreversed.
//
// Complexity:
//   - Time Complexity: O(N) — Each node is visited at most twice.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class GFG_ReverseLinkedListInGroupsOfK {

    static class Node {
        int data;
        Node next;

        Node(int key) {
            data = key;
            next = null;
        }
    }

    static void reverse(Node head, Node tail) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
    }

    public Node reverseKGroup(Node head, int k) {
        Node dummy = new Node(-1);
        Node newList = dummy;
        Node temp = head;
        while (temp != null) {
            Node tempHead = temp;
            int len = 1;
            while (len != k) {
                if (len < k && temp.next == null) {
                    Node tempTail = temp;
                    tempTail.next = null;
                    reverse(tempHead, tempTail);
                    newList.next = tempTail;
                    newList = tempHead;
                    return dummy.next;
                }
                temp = temp.next;
                len++;
            }
            Node tempTail = temp;
            Node nextGroupHead = tempTail.next;
            tempTail.next = null;
            reverse(tempHead, tempTail);
            newList.next = tempTail;
            newList = tempHead;
            temp = nextGroupHead;
        }
        return dummy.next;
    }

    // [added] Helper to build list from array
    private static Node buildList(int[] vals) {
        Node dummy = new Node(0);
        Node curr = dummy;
        for (int v : vals) {
            curr.next = new Node(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    // [added] Helper to format list for printing
    private static String listToString(Node head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.data);
            if (head.next != null) sb.append(", ");
            head = head.next;
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        GFG_ReverseLinkedListInGroupsOfK solver = new GFG_ReverseLinkedListInGroupsOfK();

        // Test 1: [1, 2, 3, 4, 5, 6, 7, 8], k = 3 -> [3, 2, 1, 6, 5, 4, 8, 7]
        System.out.println("Test 1 ([1..8], k=3): "
                + listToString(solver.reverseKGroup(buildList(new int[]{1, 2, 3, 4, 5, 6, 7, 8}), 3))
                + " (Expected: [3, 2, 1, 6, 5, 4, 8, 7])");

        // Test 2: [1, 2, 3, 4, 5], k = 3 -> [3, 2, 1, 5, 4]
        System.out.println("Test 2 ([1..5], k=3): "
                + listToString(solver.reverseKGroup(buildList(new int[]{1, 2, 3, 4, 5}), 3))
                + " (Expected: [3, 2, 1, 5, 4])");
    }
}
