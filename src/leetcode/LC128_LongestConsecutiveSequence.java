package leetcode;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

// LeetCode #128 - Longest Consecutive Sequence
// Difficulty: Medium (Blind 75 / Top Interview 150)
// Problem: Given an unsorted array of integers nums, return the length of the longest consecutive
//          elements sequence.
//          You must write an algorithm that runs in O(n) time.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHSET STREAK-LEADER PRUNING (KRISH'S SOLVE - 29 ms ⚡)
// =================================================================================================
// - Mechanics & Breakthrough:
//     1. Why Sorting Fails the Constraint:
//        Sorting takes O(N log N) time, violating the strict O(N) requirement.
//     2. O(1) Value Lookup:
//        Populate a HashSet with all numbers from nums. Duplicate values are naturally collapsed.
//     3. The Streak-Leader Optimization:
//        Only begin counting a sequence if the current number n is the true START of a sequence.
//        A number n is the start of a sequence if and only if (n - 1) is NOT in the set!
//        - If (n - 1) exists: n is in the middle/end of an existing streak -> skip immediately!
//        - If (n - 1) does NOT exist: n is the streak leader -> expand upwards using while(set.contains(curr + 1)).
//     4. Complexity Guarantee:
//        Although there is a while loop inside a for loop, each number is traversed at most twice:
//        once during the leader check, and once during sequence expansion.
//        Total operations <= 2N -> Strict O(N) Time!
//
// Complexity:
//   - Time Complexity: O(N) — Linear time to populate set and traverse streaks.
//   - Space Complexity: O(N) Auxiliary Space — for the HashSet.
// =================================================================================================

public class LC128_LongestConsecutiveSequence {

    // Approach 1: HashSet Streak-Leader Pruning (Krish's Accepted Solve - 29 ms, Strict O(N))
    public int longestConsecutive(int[] nums) {
        Set<Integer> tracker = new HashSet<>();
        for (int num : nums) {
            tracker.add(num);
        }
        int max = 0;
        for (int n : tracker) {
            // Only count if n is the start of a sequence!
            if (!tracker.contains(n - 1)) {
                int currNum = n;
                int count = 1;
                while (tracker.contains(currNum + 1)) {
                    currNum++;
                    count++;
                }
                max = Math.max(count, max);
            }
        }
        return max;
    }

    // Approach 2: Sorting with Duplicate Skipping (O(N log N) Time, O(1) Extra Space)
    public int longestConsecutiveSorting(int[] nums) {
        if (nums.length == 0) return 0;
        Arrays.sort(nums);
        int max = 1;
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) continue;
            if (nums[i - 1] + 1 == nums[i]) {
                count++;
            } else {
                max = Math.max(max, count);
                count = 1;
            }
        }
        return Math.max(max, count);
    }

    public static void main(String[] args) {
        LC128_LongestConsecutiveSequence solver = new LC128_LongestConsecutiveSequence();

        // Test 1: [100, 4, 200, 1, 3, 2] -> 4 ([1, 2, 3, 4])
        int[] test1 = {100, 4, 200, 1, 3, 2};
        System.out.println("Test 1: " + solver.longestConsecutive(test1) + " (Expected: 4)");

        // Test 2: [0, 3, 7, 2, 5, 8, 4, 6, 0, 1] -> 9 ([0, 1, 2, 3, 4, 5, 6, 7, 8])
        int[] test2 = {0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        System.out.println("Test 2: " + solver.longestConsecutive(test2) + " (Expected: 9)");

        // Test 3: [0, 1, 1, 2] -> 3
        int[] test3 = {0, 1, 1, 2};
        System.out.println("Test 3: " + solver.longestConsecutive(test3) + " (Expected: 3)");

        // Test 4: Empty array -> 0
        int[] test4 = {};
        System.out.println("Test 4: " + solver.longestConsecutive(test4) + " (Expected: 0)");

        // Test with sorting approach
        System.out.println("Sorting Test 1: " + solver.longestConsecutiveSorting(test1) + " (Expected: 4)");
    }
}
