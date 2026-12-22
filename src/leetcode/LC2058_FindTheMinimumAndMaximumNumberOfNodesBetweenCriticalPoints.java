package leetcode;

import java.util.Arrays;

// LeetCode #2058 - Find the Minimum and Maximum Number of Nodes Between Critical Points
// Difficulty: Medium (Lecture 102)
// Problem: A critical point in a linked list is defined as either a local maxima or a local minima.
//          Given a linked list head, return an array of length 2 containing [minDistance, maxDistance]
//          between any two distinct critical points. If fewer than two critical points exist, return [-1, -1].
//
// =================================================================================================
// 💡 TECHNIQUE: SINGLE-PASS FIRST & PREVIOUS CRITICAL INDEX TRACKING (O(N) TIME, O(1) SPACE - 5 ms)
// =================================================================================================
// - Mechanics:
//     1. Walk with `prev`, `curr`, and `forward = curr.next` while tracking 1-based `steps`.
//     2. Whenever `curr` is a strict local maxima or minima:
//        - On the first critical point (`firstCritical == -1`), record `firstCritical = steps`.
//        - On every subsequent critical point, update `min = Math.min(min, steps - prevCritical)`.
//        - Always update `prevCritical = steps` (never reset!).
//     3. If `min == Integer.MAX_VALUE`, fewer than 2 critical points exist -> return `[-1, -1]`.
//     4. Otherwise, `max = prevCritical - firstCritical` (last critical minus first critical).
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through the linked list.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints {

    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public int[] nodesBetweenCriticalPoints(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        int min = Integer.MAX_VALUE;
        int steps = 1;

        int firstCritical = -1;
        int prevCritical = -1;

        while (curr != null) {
            ListNode forward = curr.next;
            if (prev != null && forward != null) {
                boolean isCritical = (curr.val > prev.val && curr.val > forward.val)
                        || (curr.val < prev.val && curr.val < forward.val);

                if (isCritical) {
                    if (firstCritical == -1) {
                        firstCritical = steps;
                    } else {
                        min = Math.min(min, steps - prevCritical);
                    }
                    prevCritical = steps;
                }
            }
            prev = curr;
            curr = curr.next;
            steps++;
        }

        if (min == Integer.MAX_VALUE) {
            return new int[]{-1, -1};
        }

        int max = prevCritical - firstCritical;
        return new int[]{min, max};
    }

    // [added] Helper to build list from array
    private static ListNode buildList(int[] vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        LC2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints solver =
                new LC2058_FindTheMinimumAndMaximumNumberOfNodesBetweenCriticalPoints();

        // Test 1: [5, 3, 1, 2, 5, 1, 2] -> [1, 3]
        System.out.println("Test 1 [5,3,1,2,5,1,2]: "
                + Arrays.toString(solver.nodesBetweenCriticalPoints(buildList(new int[]{5, 3, 1, 2, 5, 1, 2})))
                + " (Expected: [1, 3])");

        // Test 2: [1, 3, 2, 2, 3, 2, 2, 2, 7] -> [3, 3]
        System.out.println("Test 2 [1,3,2,2,3,2,2,2,7]: "
                + Arrays.toString(solver.nodesBetweenCriticalPoints(buildList(new int[]{1, 3, 2, 2, 3, 2, 2, 2, 7})))
                + " (Expected: [3, 3])");

        // Test 3: [3, 1] -> [-1, -1]
        System.out.println("Test 3 [3,1]: "
                + Arrays.toString(solver.nodesBetweenCriticalPoints(buildList(new int[]{3, 1})))
                + " (Expected: [-1, -1])");
    }
}
