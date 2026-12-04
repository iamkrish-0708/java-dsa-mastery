package leetcode;

import java.util.Arrays;

// LeetCode #2798 - Number of Employees Who Met the Target
// Difficulty: Easy
// Problem: There are n employees in a company, numbered from 0 to n - 1.
//          Each employee i has worked for hours[i] hours in the company.
//          The company requires each employee to work for at least target hours.
//          You are given a 0-indexed array of non-negative integers hours of length n and a non-negative integer target.
//          Return the integer denoting the number of employees who worked at least target hours.
//
// =================================================================================================
// 💡 TECHNIQUE: SORTING VS. SINGLE-PASS LINEAR SCAN (5 ms ➔ 1 ms ⚡)
// =================================================================================================
// - Mechanics & Complexity Lesson:
//     1. Approach 1 (Sorting + Early Return — 5 ms):
//        Arrays.sort(hours) allows returning (hours.length - i) on the first element >= target.
//        However, sorting costs O(N log N) upfront, making it slower than scanning once!
//     2. Approach 2 (Straightforward Linear Scan — Krish's Optimal Solve, 1 ms):
//        A single enhanced for-loop checking (hr >= target) runs in strict O(N) time and O(1) space,
//        without mutating the input array.
//
// Complexity:
//   - Approach 1: O(N log N) Time, O(log N) Stack Space (Dual-Pivot Quicksort).
//   - Approach 2: O(N) Time, O(1) Auxiliary Space.
// =================================================================================================

public class LC2798_NumberOfEmployeesWhoMetTarget {

    // Approach 1: Sorting + Early Return (5 ms — O(N log N))
    public int numberOfEmployeesWhoMetTargetSort(int[] hours, int target) {
        Arrays.sort(hours);
        for (int i = 0; i < hours.length; i++) {
            if (hours[i] >= target) {
                return (hours.length - i);
            }
        }
        return 0;
    }

    // Approach 2: Single-Pass Linear Scan (Krish's Optimal Solve - 1 ms, O(N))
    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int count = 0;
        for (int hr : hours) {
            if (hr >= target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        LC2798_NumberOfEmployeesWhoMetTarget solver = new LC2798_NumberOfEmployeesWhoMetTarget();

        // Test 1: [0, 1, 2, 3, 4], target = 2 -> 3
        int[] test1 = {0, 1, 2, 3, 4};
        System.out.println("Test 1 Linear: " + solver.numberOfEmployeesWhoMetTarget(test1, 2) + " (Expected: 3)");
        System.out.println("Test 1 Sort:   " + solver.numberOfEmployeesWhoMetTargetSort(test1.clone(), 2) + " (Expected: 3)");

        // Test 2: [5, 1, 4, 2, 2], target = 6 -> 0
        int[] test2 = {5, 1, 4, 2, 2};
        System.out.println("Test 2 Linear: " + solver.numberOfEmployeesWhoMetTarget(test2, 6) + " (Expected: 0)");
    }
}
