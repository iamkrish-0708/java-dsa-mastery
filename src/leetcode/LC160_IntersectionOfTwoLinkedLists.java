package leetcode;

// LeetCode #160 - Intersection of Two Linked Lists
// Difficulty: Easy
// Problem: Given the heads of two singly linked-lists headA and headB, return the node at which
//          the two lists intersect. If the two linked lists have no intersection at all, return null.
//
// =================================================================================================
// 💡 TECHNIQUE: PARALLEL WALK + EXTRA-LENGTH ALIGNMENT — O(1) SPACE (KRISH'S SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Walk `a` and `b` together until one reaches `null`.
//     2. Whichever pointer is NOT `null` belongs to the longer list — count its remaining nodes
//        as `extraLen`, then advance that list's head (`headA` or `headB`) by `extraLen` steps.
//     3. Now both heads are equidistant from the tail (and from any intersection node!).
//     4. Walk both in lockstep and return the first node where `a == b` (reference equality, NOT .val!).
//
// Complexity:
//   - Time Complexity: O(M + N) — Linear traversal.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC160_IntersectionOfTwoLinkedLists {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    // Krish's Accepted Solve (O(1) Space Length Alignment)
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        ListNode a = headA;
        ListNode b = headB;
        while (a != null && b != null) {
            a = a.next;
            b = b.next;
        }
        if (a == null) {
            int extraLen = 0;
            while (b != null) {
                b = b.next;
                extraLen++;
            }
            while (extraLen > 0) {
                headB = headB.next;
                extraLen--;
            }
        } else {
            int extraLen = 0;
            while (a != null) {
                a = a.next;
                extraLen++;
            }
            while (extraLen > 0) {
                headA = headA.next;
                extraLen--;
            }
        }
        a = headA;
        b = headB;
        while (a != null && b != null) {
            if (a == b) {
                return a;
            }
            a = a.next;
            b = b.next;
        }
        return null;
    }

    public static void main(String[] args) {
        LC160_IntersectionOfTwoLinkedLists solver = new LC160_IntersectionOfTwoLinkedLists();

        // Test 1: Intersect at node 8: A = [4,1,8,4,5], B = [5,6,1,8,4,5]
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);

        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;

        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;

        ListNode ans1 = solver.getIntersectionNode(headA, headB);
        System.out.println("Test 1 (Intersect at 8): " + (ans1 != null ? ans1.val : "null") + " (Expected: 8)");

        // Test 2: No intersection: A = [2,6,4], B = [1,5]
        ListNode a2 = new ListNode(2);
        a2.next = new ListNode(6);
        a2.next.next = new ListNode(4);
        ListNode b2 = new ListNode(1);
        b2.next = new ListNode(5);
        ListNode ans2 = solver.getIntersectionNode(a2, b2);
        System.out.println("Test 2 (No intersection): " + (ans2 != null ? ans2.val : "null") + " (Expected: null)");
    }
}
