package leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// LeetCode #219 - Contains Duplicate II
// Difficulty: Easy (Top Interview 150)
// Problem: Given an integer array nums and an integer k, return true if there are two distinct
//          indices i and j in the array such that nums[i] == nums[j] and abs(i - j) <= k.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHMAP LAST-SEEN INDEX TRACKING (KRISH'S SOLVE - 30 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Avoid O(N^2) nested pair checking (which causes TLE at N = 10^5).
//     2. Maintain Map<Integer, Integer> tracker mapping each value -> most recent index seen.
//     3. Single Linear Pass:
//        - If tracker contains nums[i], check if (i - tracker.get(nums[i])) <= k -> return true.
//        - Always update tracker.put(nums[i], i) because a newer (closer) index maximizes the chance
//          for any subsequent duplicate to fall within distance k.
//
// - Alternative (Sliding Window + HashSet):
//     Maintain a HashSet of at most k elements representing the active window [i - k .. i - 1].
//     If !window.add(nums[i]), a duplicate exists within distance k -> return true!
//     If i >= k, evict nums[i - k] from window.
//
// Complexity:
//   - Time Complexity: O(N) — Single linear pass with O(1) average HashMap operations.
//   - Space Complexity: O(min(N, k)) for Sliding Window / O(N) for HashMap.
// =================================================================================================

public class LC219_ContainsNearbyDuplicate {

    // Approach 1: HashMap Last-Seen Index Tracking (Krish's Accepted Solve - 30 ms)
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> tracker = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (tracker.containsKey(nums[i])) {
                if (Math.abs(i - tracker.get(nums[i])) <= k) {
                    return true;
                }
            }
            tracker.put(nums[i], i);
        }
        return false;
    }

    // Approach 2: Fixed-Size Sliding Window with HashSet (O(min(N, k)) Space)
    public boolean containsNearbyDuplicateWindow(int[] nums, int k) {
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!window.add(nums[i])) {
                return true;
            }
            if (window.size() > k) {
                window.remove(nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LC219_ContainsNearbyDuplicate solver = new LC219_ContainsNearbyDuplicate();

        // Test 1: [1, 2, 3, 1], k = 3 -> true
        System.out.println("Test 1: " + solver.containsNearbyDuplicate(new int[]{1, 2, 3, 1}, 3) + " (Expected: true)");

        // Test 2: [1, 0, 1, 1], k = 1 -> true
        System.out.println("Test 2: " + solver.containsNearbyDuplicate(new int[]{1, 0, 1, 1}, 1) + " (Expected: true)");

        // Test 3: [1, 2, 3, 1, 2, 3], k = 2 -> false
        System.out.println("Test 3: " + solver.containsNearbyDuplicate(new int[]{1, 2, 3, 1, 2, 3}, 2) + " (Expected: false)");

        // Window check
        System.out.println("Window Test 1: " + solver.containsNearbyDuplicateWindow(new int[]{1, 2, 3, 1}, 3) + " (Expected: true)");
    }
}
