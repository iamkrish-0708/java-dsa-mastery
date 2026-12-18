package gfg;

// GeeksforGeeks - Add 1 to a Linked List Number
// Difficulty: Medium
// Problem: You are given a linked list where each element in the list is a node and have an
//          integer data. You need to add 1 to the number formed by concatenating all the list
//          node numbers together and return the head of the modified linked list.
//
// =================================================================================================
// 💡 TECHNIQUE: REVERSE -> CARRY -> REVERSE O(N) O(1) (KRISH'S OPTIMAL SOLVE) & PRE-LECTURE SOLVE
// =================================================================================================
// - Mechanics:
//     1. Walk `temp` to the tail node. If `temp.data != 9`, increment and return immediately.
//     2. While `temp.data == 9`:
//        - If `temp == head` (all 9's like 999), set `temp.data = 0`, prepend `new Node(1)` as new head.
//        - Else set `temp.data = 0` and walk `t` from `head` to find `temp`'s predecessor.
//     3. Increment the non-9 node where the loop stops and return `head`.
//
// Complexity:
//   - Approach 1 (Reverse -> Carry -> Reverse): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (Tail-Backward Rescan): Time O(N) avg / O(N^2) worst (all 9's), Space O(1).
// =================================================================================================

public class GFG_Add1ToALinkedListNumber {

    static class Node {
        int data;
        Node next;

        Node(int x) {
            data = x;
            next = null;
        }
    }

    static Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }

    // Approach 1: Optimal O(N) Time, O(1) Space — Reverse -> Add Carry -> Reverse (Krish's Accepted Solve)
    public Node addOne(Node head) {
        head = reverse(head);
        Node curr = head;
        int carry = 1;
        while (curr != null && carry > 0) {
            int sum = curr.data + carry;
            curr.data = sum % 10;
            carry = sum / 10;
            if (curr.next == null && carry > 0) {
                curr.next = new Node(carry);
                break;
            }
            curr = curr.next;
        }
        return reverse(head);
    }

    // Approach 2: Tail-Backward Carry Propagation (Krish's Independent Pre-Lecture Solve)
    public Node addOneTailRescan(Node head) {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        if (temp.data != 9) {
            temp.data += 1;
            return head;
        } else {
            while (temp.data == 9) {
                if (temp == head) {
                    temp.data = 0;
                    Node newHead = new Node(1);
                    newHead.next = head;
                    head = newHead;
                    return head;
                }
                temp.data = 0;
                Node t = head;
                while (t.next != temp) {
                    t = t.next;
                }
                temp = t;
            }
            temp.data += 1;
            return head;
        }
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
        GFG_Add1ToALinkedListNumber solver = new GFG_Add1ToALinkedListNumber();

        // Test 1: [1, 2, 3] -> [1, 2, 4]
        Node t1 = buildList(new int[]{1, 2, 3});
        System.out.println("Test 1 [1,2,3]: " + listToString(solver.addOne(t1)) + " (Expected: [1, 2, 4])");

        // Test 2: [4, 5, 9] -> [4, 6, 0]
        Node t2 = buildList(new int[]{4, 5, 9});
        System.out.println("Test 2 [4,5,9]: " + listToString(solver.addOne(t2)) + " (Expected: [4, 6, 0])");

        // Test 3: [9, 9, 9] -> [1, 0, 0, 0]
        Node t3 = buildList(new int[]{9, 9, 9});
        System.out.println("Test 3 [9,9,9]: " + listToString(solver.addOne(t3)) + " (Expected: [1, 0, 0, 0])");
    }
}
