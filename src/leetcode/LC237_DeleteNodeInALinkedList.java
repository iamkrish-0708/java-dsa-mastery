package leetcode;

// LeetCode #237 - Delete Node in a Linked List
// Difficulty: Medium
// Problem: There is a singly-linked list head and we want to delete a node node in it.
//          You are given the node to be deleted node. You will not be given access to the first node of head.
//          All the values of the linked list are unique, and it is guaranteed that the given node
//          node is not the last node in the linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: VALUE CLONING & SUCCESSOR BYPASS (KRISH'S 151ST SOLVE ⚡)
// =================================================================================================
// - Mechanics ("Identity Theft" Trick):
//     Since we have no access to the previous node (so we cannot change prev.next):
//     1. Copy the next node's value into the current node: node.val = node.next.val.
//     2. Bypass (delete) the next node: node.next = node.next.next.
//     Notice: prev still points to the same physical node object, which now holds the next value
//     and points to node.next.next!
//
// Complexity:
//   - Time Complexity: O(1) — Strictly two pointer/value assignments.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC237_DeleteNodeInALinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) { val = x; }
    }

    // Approach 1: Value Cloning & Successor Bypass (Krish's Accepted Solve - O(1))
    public void deleteNode(ListNode node) {
        node.val = node.next.val;
        node.next = node.next.next;
    }

    public static void main(String[] args) {
        LC237_DeleteNodeInALinkedList solver = new LC237_DeleteNodeInALinkedList();

        // Build: 1 -> 2 -> 3 -> 4 -> null, delete node 2
        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        solver.deleteNode(n2);

        System.out.print("After deleting 2: ");
        ListNode curr = n1;
        while (curr != null) {
            System.out.print(curr.val + (curr.next != null ? " -> " : " -> null\n"));
            curr = curr.next;
        }
        System.out.println("Expected: 1 -> 3 -> 4 -> null"); // [added]
    }
}
