package leetcode;

// =================================================================================================
// Title:      LeetCode #206 - Reverse Linked List
// Difficulty: Easy
// Topics:     Linked List, Two Pointers (Blind 75 / Top Interview 150)
// Link:       https://leetcode.com/problems/reverse-linked-list/
// Approach:   Three-Pointer Iterative Reversal (prevNode, currNode, nextNode)
// Complexity: Time: O(N) | Space: O(1)
// Pitfalls:   Handle empty list (head == null) before reading head.next, and link the final node
//             after the loop when nextNode reaches null.
// =================================================================================================

public class LC206_ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Approach: Iterative Three-Pointer Reversal (Krish's Accepted Solve - 0 ms)
    public ListNode reverseList(ListNode head) {
        ListNode prevNode = null;
        ListNode currNode = head;
        if (currNode == null) {
            return currNode;
        }
        ListNode nextNode = head.next;
        while (nextNode != null) {
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
            nextNode = nextNode.next;
        }
        currNode.next = prevNode;
        head = currNode;
        return head;
    }

    // Approach 2: Lecture Iterative Reversal (looping on currNode != null handles empty & tail inside loop)
    public ListNode reverseListLecture(ListNode head) {
        ListNode prevNode = null;
        ListNode currNode = head;
        while (currNode != null) {
            ListNode nextNode = currNode.next;
            currNode.next = prevNode;
            prevNode = currNode;
            currNode = nextNode;
        }
        head = prevNode;
        return head;
    }

    // Approach 3: Recursive Reversal (Krish's Independent Pre-Lecture Solve - 0 ms)
    static ListNode recursiveSolver(ListNode prev, ListNode curr) {
        if (curr == null) {
            return prev;
        }
        ListNode nextNode = curr.next;
        curr.next = prev;
        prev = curr;
        curr = nextNode;
        return recursiveSolver(prev, curr);
    }

    public ListNode reverseListRecursive(ListNode head) {
        return recursiveSolver(null, head);
    }

    private static String listToString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) sb.append(", ");
            head = head.next;
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        LC206_ReverseLinkedList solver = new LC206_ReverseLinkedList();

        ListNode h1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        System.out.println("Test 1: " + listToString(solver.reverseList(h1)) + " (Expected: [5, 4, 3, 2, 1])");

        ListNode h2 = new ListNode(1, new ListNode(2));
        System.out.println("Test 2: " + listToString(solver.reverseList(h2)) + " (Expected: [2, 1])");

        System.out.println("Test 3 (empty): " + listToString(solver.reverseList(null)) + " (Expected: [])");

        ListNode h3 = new ListNode(1, new ListNode(2, new ListNode(3)));
        System.out.println("Lecture Test: " + listToString(solver.reverseListLecture(h3)) + " (Expected: [3, 2, 1])");

        ListNode h4 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4))));
        System.out.println("Recursive Test: " + listToString(solver.reverseListRecursive(h4)) + " (Expected: [4, 3, 2, 1])");
    }
}
