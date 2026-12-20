package gfg;

// GeeksforGeeks - Sort a linked list of 0s, 1s and 2s
// Difficulty: Medium
// Problem: Given the head of a linked list where nodes can contain values 0s, 1s, and 2s only.
//          Your task is to rearrange the list so that all 0s appear at the beginning, followed
//          by all 1s, and then all 2s.
//
// =================================================================================================
// 💡 TECHNIQUE: THREE DUMMY-HEAD BUCKETS + IN-PLACE STITCHING (O(N) TIME, O(1) SPACE)
// =================================================================================================
// - Mechanics & Key Traps Avoided:
//     1. GFG `Node` only provides `Node(int d)` (no `Node(val, next)`) and uses `.data` (not `.val`).
//     2. Give each bucket (0, 1, 2) its own dummy head + tail (`zeroHead`/`zeroTail`, etc.) so
//        appending never hits NPE.
//     3. Stitch the three buckets AFTER the loop:
//        - `zeroTail.next = (oneHead.next != null) ? oneHead.next : twoHead.next;` (handles missing 1s)
//        - `oneTail.next = twoHead.next;`
//        - `twoTail.next = null;` (cuts stale `.next` link to prevent cycles!)
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the linked list.
//   - Space Complexity: O(1) Auxiliary Space — 3 dummy nodes + pointer references.
// =================================================================================================

public class GFG_SortLinkedListOf0s1s2s {

    static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    public Node segregate(Node head) {
        Node zeroHead = new Node(-1), zeroTail = zeroHead;
        Node oneHead = new Node(-1), oneTail = oneHead;
        Node twoHead = new Node(-1), twoTail = twoHead;
        Node temp = head;
        while (temp != null) {
            if (temp.data == 0) {
                zeroTail.next = temp;
                zeroTail = zeroTail.next;
            } else if (temp.data == 1) {
                oneTail.next = temp;
                oneTail = oneTail.next;
            } else {
                twoTail.next = temp;
                twoTail = twoTail.next;
            }
            temp = temp.next;
        }
        zeroTail.next = (oneHead.next != null) ? oneHead.next : twoHead.next;
        oneTail.next = twoHead.next;
        twoTail.next = null;
        return zeroHead.next;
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
        GFG_SortLinkedListOf0s1s2s solver = new GFG_SortLinkedListOf0s1s2s();

        // Test 1: [1, 2, 2, 1, 2, 0, 2, 2] -> [0, 1, 1, 2, 2, 2, 2, 2]
        Node t1 = buildList(new int[]{1, 2, 2, 1, 2, 0, 2, 2});
        System.out.println("Test 1: " + listToString(solver.segregate(t1)) + " (Expected: [0, 1, 1, 2, 2, 2, 2, 2])");

        // Test 2: Missing 1s [2, 0, 2, 0] -> [0, 0, 2, 2]
        Node t2 = buildList(new int[]{2, 0, 2, 0});
        System.out.println("Test 2 (No 1s): " + listToString(solver.segregate(t2)) + " (Expected: [0, 0, 2, 2])");

        // Test 3: Only 2s [2, 2] -> [2, 2]
        Node t3 = buildList(new int[]{2, 2});
        System.out.println("Test 3 (Only 2s): " + listToString(solver.segregate(t3)) + " (Expected: [2, 2])");
    }
}
