package leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// =================================================================================================
// Title:      LeetCode #1 - Two Sum
// Difficulty: Easy
// Topics:     Array, Hash Table
// Link:       https://leetcode.com/problems/two-sum/
// Approach:   1) HashMap Complement Lookup (O(N) Time, O(N) Space)
//             2) Brute-Force Pair Enumeration (O(N^2) Time, O(1) Space)
// Complexity: Time: O(N) | Space: O(N)
// Pitfalls:   Do not reuse the same element twice (insert into map AFTER checking complement).
// =================================================================================================

public class LC1_TwoSum {

    // Approach 1: HashMap Complement Lookup (Optimal - O(N) Time)
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        return new int[]{};
    }

    // Approach 2: Brute-Force Pair Enumeration (Comparison - O(N^2) Time)
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        LC1_TwoSum solver = new LC1_TwoSum();
        System.out.println("Test 1: " + Arrays.toString(solver.twoSum(new int[]{2, 7, 11, 15}, 9)) + " (Expected: [0, 1])");
        System.out.println("Test 2: " + Arrays.toString(solver.twoSum(new int[]{3, 2, 4}, 6)) + " (Expected: [1, 2])");
        System.out.println("Test 3: " + Arrays.toString(solver.twoSum(new int[]{3, 3}, 6)) + " (Expected: [0, 1])");
        System.out.println("Brute Force Test 1: " + Arrays.toString(solver.twoSumBruteForce(new int[]{2, 7, 11, 15}, 9)) + " (Expected: [0, 1])");
    }
}
