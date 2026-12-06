package leetcode;

// LeetCode #2413 - Smallest Even Multiple
// Difficulty: Easy
// Problem: Given a positive integer n, return the smallest positive integer that is a multiple of both 2 and n.
//
// =================================================================================================
// 💡 TECHNIQUE: MULTIPLE SEARCH & BITWISE PARITY (KRISH'S SOLVE - 0 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics & Insight:
//     1. Approach 1 (Iterative Multiple Check — Krish's Solve, 0 ms Beats 100%):
//        Test consecutive multiples n * 1, n * 2, ... until (n * i) % 2 == 0.
//        Since either n * 1 (when n is even) or n * 2 (when n is odd) is always even,
//        the loop runs at most 2 iterations -> effectively O(1) time!
//     2. Approach 2 (Direct Bitwise Parity — O(1) One-Liner):
//        Check LSB via (n & 1) == 0: if even return n, else bit-shift left by 1 (n << 1).
//
// Complexity:
//   - Time Complexity: O(1) — Strictly at most 2 iterations (or 1 bitwise operation).
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC2413_SmallestEvenMultiple {

    // Approach 1: Iterative Multiple Check (Krish's Accepted Solve - 0 ms Beats 100%)
    public int smallestEvenMultiple(int n) {
        int i = 1;
        while (i > 0) {
            if ((n * i) % 2 == 0) {
                return (n * i);
            }
            i++;
        }
        return 0;
    }

    // Approach 2: Direct Bitwise Parity (0 ms Beats 100%)
    public int smallestEvenMultipleBitwise(int n) {
        return (n & 1) == 0 ? n : (n << 1);
    }

    public static void main(String[] args) {
        LC2413_SmallestEvenMultiple solver = new LC2413_SmallestEvenMultiple();

        // Test 1: n = 5 -> 10
        System.out.println("Test 1 (5): " + solver.smallestEvenMultiple(5) + " (Expected: 10)");
        System.out.println("Bitwise (5): " + solver.smallestEvenMultipleBitwise(5) + " (Expected: 10)");

        // Test 2: n = 6 -> 6
        System.out.println("Test 2 (6): " + solver.smallestEvenMultiple(6) + " (Expected: 6)");
    }
}
