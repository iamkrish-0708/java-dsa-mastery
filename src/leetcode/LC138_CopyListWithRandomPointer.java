package leetcode;

import java.util.HashMap;

// LeetCode #138 - Copy List with Random Pointer
// Difficulty: Medium (Top Interview 150)
// Problem: A linked list of length n is given such that each node contains an additional random
//          pointer, which could point to any node in the list, or null. Construct a deep copy
//          of the list.
//
// =================================================================================================
// 💡 TECHNIQUE: O(1) SPACE NODE INTERLEAVING (LEC 104) & HASHMAP<NODE, NODE> (KRISH'S SOLVES)
// =================================================================================================
// - Mechanics:
//     1. Pass 1: Clone each `oldList` node's value into a new `dummy` chain while recording
//        `nodesMap.put(oldList, newList)`.
//     2. Pass 2: Walk both lists together; set `newList.random = nodesMap.get(oldList.random)`
//        when `oldList.random != null` (else `null`).
//
// Complexity:
//   - Approach 1 (Interleave -> Wire Random -> Detach): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (HashMap<Node, Node>): Time O(N), Space O(N) — great interview-first solve.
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

    // Approach 1: Optimal O(1) Space Node Interleaving (Krish's Lecture 104 Solve)
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Node old = head;
        // add clone nodes
        while (old != null) {
            Node clone = new Node(old.val);
            clone.next = old.next;
            old.next = clone;
            old = clone.next;
        }
        // add random pointers
        old = head;
        while (old != null) {
            if (old.random != null) {
                Node clone = old.next;
                clone.random = old.random.next; // imp formula
            }
            old = old.next.next;
        }
        // detach clone list
        Node temp = head;
        Node cloneList = head.next;
        while (temp != null) {
            Node oldNode = temp;
            Node cloneNode = temp.next;
            oldNode.next = cloneNode.next;
            if (cloneNode.next != null) {
                cloneNode.next = cloneNode.next.next;
            }
            temp = temp.next;
        }
        return cloneList;
    }

    // Approach 2: HashMap<Node, Node> Mapping (Krish's Independent Pre-Optimal Solve)
    public Node copyRandomListHashMap(Node head) {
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
