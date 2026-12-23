package leetcode;

import java.util.HashMap;

// LeetCode #138 - Copy List with Random Pointer
// Difficulty: Medium (Top Interview 150)
// Problem: A linked list of length n is given such that each node contains an additional random
//          pointer, which could point to any node in the list, or null. Construct a deep copy
//          of the list.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHMAP<NODE, NODE> DEEP COPY (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Pass 1: Clone each `oldList` node's value into a new `dummy` chain while recording
//        `nodesMap.put(oldList, newList)`.
//     2. Pass 2: Walk both lists together; set `newList.random = nodesMap.get(oldList.random)`
//        when `oldList.random != null` (else `null`).
//
// Complexity:
//   - Time Complexity: O(N) — Two linear passes.
//   - Space Complexity: O(N) — HashMap mapping original nodes to cloned nodes.
// =================================================================================================

public class LC138_CopyListWithRandomPointer {

    static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }

    // Approach 1: HashMap<Node, Node> Mapping (Krish's Accepted Solve)
    public Node copyRandomList(Node head) {
        HashMap<Node, Node> nodesMap = new HashMap<>();
        Node oldList = head;
        Node dummy = new Node(-1);
        Node newList = dummy;
        while (oldList != null) {
            newList.next = new Node(oldList.val);
            newList = newList.next;
            nodesMap.put(oldList, newList);
            oldList = oldList.next;
        }
        newList = dummy.next;
        oldList = head;
        while (oldList != null) {
            if (oldList.random != null) {
                newList.random = nodesMap.get(oldList.random);
            } else {
                newList.random = null;
            }
            newList = newList.next;
            oldList = oldList.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        LC138_CopyListWithRandomPointer solver = new LC138_CopyListWithRandomPointer();

        // Test 1: [[7,null],[13,0],[11,4],[10,2],[1,0]]
        Node n0 = new Node(7), n1 = new Node(13), n2 = new Node(11), n3 = new Node(10), n4 = new Node(1);
        n0.next = n1; n1.next = n2; n2.next = n3; n3.next = n4;
        n1.random = n0;
        n2.random = n4;
        n3.random = n2;
        n4.random = n0;

        Node copy = solver.copyRandomList(n0);
        System.out.println("Test 1 deep copy distinct refs: " + (copy != n0 && copy.next.random == copy)
                + ", values: [" + copy.val + ", " + copy.next.val + ", " + copy.next.next.val + ", "
                + copy.next.next.next.val + ", " + copy.next.next.next.next.val + "]");

        // Test 2: Empty list -> null
        System.out.println("Test 2 (null): " + solver.copyRandomList(null) + " (Expected: null)");
    }
}
