package leetcode;

// LeetCode #2894 - Divisible and Non-divisible Sums Difference
// Difficulty: Easy
// Problem: You are given positive integers n and m.
//          Define two integers as follows:
//          - num1: The sum of all integers in the range [1, n] (both inclusive) that are not divisible by m.
//          - num2: The sum of all integers in the range [1, n] (both inclusive) that are divisible by m.
//          Return the integer num1 - num2.
//
// =================================================================================================
// 💡 TECHNIQUE: LINEAR MODULO ACCUMULATION & O(1) ARITHMETIC PROGRESSION (1 ms ➔ 0 ms ⚡)
// =================================================================================================
// - Mechanics:
//     1. Approach 1 (Linear Accumulation — Krish's Solve, 1 ms):
//        Iterate i from 1 to n:
//        - Partition numbers into divisible sum (num1) and non-divisible sum (num2).
//        - Return (num2 - num1).
//     2. Approach 2 (O(1) Closed-Form Math — 0 ms Beats 100%):
//        Total sum of [1..n] = n * (n + 1) / 2.
//        Number of multiples of m in [1..n] is k = n / m.
//        Sum of multiples = m * k * (k + 1) / 2.
//        Since nonDivisible = total - divisible, the difference is:
//        total - 2 * divisible.
//
// Complexity:
//   - Time Complexity: O(N) for linear pass / O(1) for arithmetic progression formula.
//   - Space Complexity: O(1) Auxiliary Space.
// =================================================================================================

public class LC2894_DivisibleAndNonDivisibleSumsDifference {

    // Approach 1: Linear Modulo Partitioning (Krish's Accepted Solve - 1 ms)
    public int differenceOfSums(int n, int m) {
        int num1 = 0;
        int num2 = 0;
        for (int i = 1; i <= n; i++) {
            if ((i % m) == 0) {
                num1 += i;
            } else {
                num2 += i;
            }
        }
        return (num2 - num1);
    }

    // Approach 2: O(1) Closed-Form Arithmetic Progression (0 ms Beats 100%)
    public int differenceOfSumsMath(int n, int m) {
        int totalSum = n * (n + 1) / 2;
        int k = n / m;
        int divisibleSum = m * k * (k + 1) / 2;
        return totalSum - 2 * divisibleSum;
    }

    public static void main(String[] args) {
        LC2894_DivisibleAndNonDivisibleSumsDifference solver = new LC2894_DivisibleAndNonDivisibleSumsDifference();

        // Test 1: n = 10, m = 3 -> (1+2+4+5+7+8+10) - (3+6+9) = 37 - 18 = 19
        System.out.println("Test 1 (10, 3): " + solver.differenceOfSums(10, 3) + " (Expected: 19)");
        System.out.println("Math Test 1 (10, 3): " + solver.differenceOfSumsMath(10, 3) + " (Expected: 19)");

        // Test 2: n = 5, m = 6 -> 15 - 0 = 15
        System.out.println("Test 2 (5, 6): " + solver.differenceOfSums(5, 6) + " (Expected: 15)");

        // Test 3: n = 5, m = 1 -> 0 - 15 = -15
        System.out.println("Test 3 (5, 1): " + solver.differenceOfSums(5, 1) + " (Expected: -15)");
    }
}
