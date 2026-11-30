package leetcode;

// LeetCode #263 - Ugly Number
// Difficulty: Easy
// Problem: An ugly number is a positive integer whose prime factors are limited to 2, 3, and 5.
//          Given an integer n, return true if n is an ugly number.
//
// =================================================================================================
// 💡 TECHNIQUE: PRIME FACTOR STRIPPING VIA WHILE LOOPS (KRISH'S SOLVE - 2 ms ➔ 1 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Non-Positive Guard:
//        If n <= 0, return false (ugly numbers must be strictly positive integers).
//     2. Repeated Factor Division:
//        Strip away all factors of 2 by repeatedly dividing while n % 2 == 0.
//        Strip away all factors of 3 by repeatedly dividing while n % 3 == 0.
//        Strip away all factors of 5 by repeatedly dividing while n % 5 == 0.
//     3. Final Invariant:
//        If the original number had only prime factors 2, 3, and 5, n will be reduced all the way to 1.
//        If any other prime factor existed (e.g. 7, 11, 13), it cannot be divided away, leaving n > 1.
//        Therefore, return n == 1.
//
// Complexity:
//   - Time Complexity: O(log N) — At each step, n is divided by at least 2, 3, or 5.
//   - Space Complexity: O(1) Auxiliary Space — In-place variable mutation.
// =================================================================================================

public class LC263_UglyNumber {

    // Approach 1: Prime Factor Stripping (Krish's Accepted Solve - 2 ms)
    public boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        while (n % 2 == 0) {
            n /= 2;
        }
        while (n % 3 == 0) {
            n /= 3;
        }
        while (n % 5 == 0) {
            n /= 5;
        }
        return n == 1;
    }

    // Approach 2: Clean Factor Array Loop (1 ms Beats 100%)
    public boolean isUglyLoop(int n) {
        if (n <= 0) return false;
        for (int factor : new int[]{2, 3, 5}) {
            while (n % factor == 0) {
                n /= factor;
            }
        }
        return n == 1;
    }

    public static void main(String[] args) {
        LC263_UglyNumber solver = new LC263_UglyNumber();

        // Test 1: 6 -> true (2 * 3)
        System.out.println("Test 1 (6): " + solver.isUgly(6) + " (Expected: true)");

        // Test 2: 1 -> true (no prime factors)
        System.out.println("Test 2 (1): " + solver.isUgly(1) + " (Expected: true)");

        // Test 3: 14 -> false (2 * 7)
        System.out.println("Test 3 (14): " + solver.isUgly(14) + " (Expected: false)");

        // Test 4: 8 -> true (2^3)
        System.out.println("Test 4 (8): " + solver.isUgly(8) + " (Expected: true)");

        // Test 5: 0 -> false
        System.out.println("Test 5 (0): " + solver.isUgly(0) + " (Expected: false)");
    }
}
