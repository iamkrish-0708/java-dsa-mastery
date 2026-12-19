package gfg;

import java.util.HashSet;
import java.util.Set;

// GeeksforGeeks - Find length of Loop (Cycle Length in Linked List)
// Difficulty: Easy
// Problem: Given the head of a linked list, determine whether the list contains a loop. If a loop
//          is present, return the number of nodes in the loop, otherwise return 0.
//
// =================================================================================================
// 💡 TECHNIQUE: FLOYD'S CYCLE + DO-WHILE COUNT O(1) SPACE & HASHSET<NODE> (KRISH'S SOLVES)
// =================================================================================================
// - Mechanics:
//     1. Traverse with `Set<Node> seen` (node references, NOT data values).
//     2. On the first repeated node (`!seen.add(temp)`), `temp` is inside the cycle.
//     3. Call `sizeOfLoop(temp)` with a `do-while (t != temp)` loop to count all cycle nodes.
//     (Note: Can also be done in O(1) space by calling `sizeOfLoop(slow)` when Floyd's slow == fast.)
//
// Complexity:
//   - Approach 1 (Floyd's Slow/Fast): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (HashSet<Node>): Time O(N), Space O(N).
// =================================================================================================

public class GFG_FindLengthOfLoop {

    static class Node {
        int data;
        Node next;

        Node(int x) {
            data = x;
            next = null;
        }
    }

    static int sizeOfLoop(Node temp) {
        int size = 0;
        Node t = temp;
        do {
            t = t.next;
            size++;
        } while (t != temp);
        return size;
    }

    // Approach 1: Optimal O(1) Space Floyd's Slow/Fast + sizeOfLoop (Krish's Accepted Solve)
    public int lengthOfLoop(Node head) {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return sizeOfLoop(slow);
            }
        }
        return 0;
    }

    // Approach 2: Brute Force HashSet<Node> + sizeOfLoop (Krish's Initial Accepted Solve)
    public int lengthOfLoopHashSet(Node head) {
        Set<Node> seen = new HashSet<>();
        Node temp = head;
        while (temp != null) {
            if (seen.add(temp)) {
                temp = temp.next;
            } else {
                return sizeOfLoop(temp);
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        GFG_FindLengthOfLoop solver = new GFG_FindLengthOfLoop();

        // Test 1: Cycle of length 4: 1 -> 2 -> 3 -> 4 -> 5 -> back to 2
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        Node n5 = new Node(5);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;
        n5.next = n2;
        System.out.println("Test 1 (Cycle len 4): " + solver.lengthOfLoop(n1) + " (Expected: 4)");

        // Test 2: No cycle: 1 -> 2 -> 3 -> null -> 0
        Node a1 = new Node(1);
        a1.next = new Node(2);
        a1.next.next = new Node(3);
        System.out.println("Test 2 (No cycle): " + solver.lengthOfLoop(a1) + " (Expected: 0)");
    }
}
