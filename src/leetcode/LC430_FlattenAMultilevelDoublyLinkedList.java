package leetcode;

// LeetCode #430 - Flatten a Multilevel Doubly Linked List
// Difficulty: Medium
// Problem: You are given a doubly linked list, which contains nodes that have a next pointer,
//          a previous pointer, and an additional child pointer. Flatten the list so that all the
//          nodes appear in a single-level, doubly linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: IN-PLACE CHILD SPLICE WITH NULL-NEXT GUARD (KRISH'S LECTURE 101 SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Walk `temp` from `head`; whenever `temp.child != null`:
//        - Clear `temp.child = null`, link `p1.next = children` and `children.prev = p1`.
//        - If `temp.next == null`, the child branch simply becomes the new tail.
//        - Else save `p2 = temp.next`, walk to the end of `children`, and stitch
//          `children.next = p2; p2.prev = children;`.
//     (Note: Because `children` is spliced directly at `p1.next`, `temp = temp.next` naturally
//      walks into `children` next—meaning the recursive `solve(head)` call isn't even needed!)
//
// Complexity:
//   - Time Complexity: O(N) without the redundant `solve(head)` re-scan (each node visited <= 2x).
//   - Space Complexity: O(1) Auxiliary Space (or O(depth) with recursion).
// =================================================================================================

public class LC430_FlattenAMultilevelDoublyLinkedList {

    static class Node {
        public int val;
        public Node prev;
        public Node next;
        public Node child;

        public Node() {}
        public Node(int val) { this.val = val; }
    }

    static Node solve(Node head) {
        Node temp = head;
        while (temp != null) {
            if (temp.child != null) {
                Node children = temp.child;
                Node p1 = temp;
                if (temp.next == null) {
                    p1.child = null;
                    p1.next = children;
                    children.prev = p1;
                } else {
                    Node p2 = temp.next;
                    temp.child = null;
                    p1.next = children;
                    children.prev = p1;
                    while (children.next != null) {
                        children = children.next;
                    }
                    children.next = p2;
                    p2.prev = children;
                }
                solve(head);
            }
            temp = temp.next;
        }
        return head;
    }

    // Krish's Accepted Solve
    public Node flatten(Node head) {
        return solve(head);
    }

    // [added] Helper to format doubly linked list for printing
    private static String listToString(Node head) {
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
        LC430_FlattenAMultilevelDoublyLinkedList solver = new LC430_FlattenAMultilevelDoublyLinkedList();

        // Test 1: 1-2-3-4-5-6 with 3.child = 7-8-9-10 and 8.child = 11-12
        Node n1 = new Node(1), n2 = new Node(2), n3 = new Node(3), n4 = new Node(4), n5 = new Node(5), n6 = new Node(6);
        n1.next = n2; n2.prev = n1;
        n2.next = n3; n3.prev = n2;
        n3.next = n4; n4.prev = n3;
        n4.next = n5; n5.prev = n4;
        n5.next = n6; n6.prev = n5;

        Node n7 = new Node(7), n8 = new Node(8), n9 = new Node(9), n10 = new Node(10);
        n7.next = n8; n8.prev = n7;
        n8.next = n9; n9.prev = n8;
        n9.next = n10; n10.prev = n9;

        Node n11 = new Node(11), n12 = new Node(12);
        n11.next = n12; n12.prev = n11;

        n3.child = n7;
        n8.child = n11;

        System.out.println("Test 1: " + listToString(solver.flatten(n1))
                + " (Expected: [1, 2, 3, 7, 8, 11, 12, 9, 10, 4, 5, 6])");

        // Test 2: Single node with child at tail: 1 -> child 2 -> child 3
        Node t1 = new Node(1), t2 = new Node(2), t3 = new Node(3);
        t1.child = t2;
        t2.child = t3;
        System.out.println("Test 2 (Tail children): " + listToString(solver.flatten(t1))
                + " (Expected: [1, 2, 3])");
    }
}
