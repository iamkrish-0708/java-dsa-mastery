package leetcode;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

// LeetCode #2824 - Count Pairs Whose Sum is Less than Target
// Difficulty: Easy
// Problem: Given a 0-indexed integer array nums of length n and an integer target, return the number
//          of pairs (i, j) where 0 <= i < j < n and nums[i] + nums[j] < target.
//
// =================================================================================================
// 💡 TECHNIQUE: PAIR ENUMERATION & TWO-POINTER WINDOW COUNTING (KRISH'S SOLVE - 3 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Approach 1 (Nested Pair Scan — Krish's Accepted Solve, 3 ms):
//        For small constraints (n <= 50), enumerate all unique pairs (i, j) with i < j
//        and increment count whenever nums.get(i) + nums.get(j) < target.
//     2. Approach 2 (Sorting + Two Pointers — O(N log N) Scalable):
//        Sort nums ascending, initialize left = 0, right = n - 1.
//        - If nums[left] + nums[right] < target: every element from (left + 1) to right also
//          forms a valid pair with left! Add (right - left) to count and advance left++.
//        - Else: sum is too large, shrink right--.
//
// Complexity:
//   - Approach 1: O(N^2) Time, O(1) Auxiliary Space.
//   - Approach 2: O(N log N) Time, O(1) Auxiliary Space.
// =================================================================================================

public class LC2824_CountPairsWhoseSumIsLessThanTarget {

    // Approach 1: Pair Enumeration (Krish's Accepted Solve - 3 ms)
    public int countPairs(List<Integer> nums, int target) {
        int count = 0;
        for (int i = 0; i < nums.size() - 1; i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                if ((nums.get(i) + nums.get(j)) < target) {
                    count++;
                }
            }
        }
        return count;
    }

    // Approach 2: Sorting + Two Pointers (O(N log N))
    public int countPairsTwoPointers(List<Integer> nums, int target) {
        Collections.sort(nums);
        int left = 0;
        int right = nums.size() - 1;
        int count = 0;
        while (left < right) {
            if (nums.get(left) + nums.get(right) < target) {
                count += (right - left);
                left++;
            } else {
                right--;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LC2824_CountPairsWhoseSumIsLessThanTarget solver = new LC2824_CountPairsWhoseSumIsLessThanTarget();

        // Test 1: [-1, 1, 2, 3, 1], target = 2 -> 3
        List<Integer> test1 = Arrays.asList(-1, 1, 2, 3, 1);
        System.out.println("Test 1: " + solver.countPairs(test1, 2) + " (Expected: 3)");
        System.out.println("Test 1 TwoPointers: " + solver.countPairsTwoPointers(new java.util.ArrayList<>(test1), 2) + " (Expected: 3)");

        // Test 2: [-6, 2, 5, -2, -7, -1, 3], target = -2 -> 10
        List<Integer> test2 = Arrays.asList(-6, 2, 5, -2, -7, -1, 3);
        System.out.println("Test 2: " + solver.countPairs(test2, -2) + " (Expected: 10)");
    }
}
