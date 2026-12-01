package leetcode;

// LeetCode #3110 - Score of a String
// Difficulty: Easy
// Problem: You are given a string s. The score of a string is defined as the sum of the
//          absolute difference between the ASCII values of adjacent characters.
//          Return the score of s.
//
// =================================================================================================
// 💡 TECHNIQUE: ADJACENT TWO-POINTER ASCII DIFFERENCE (KRISH'S SOLVE - 1 ms ⚡ BEATS 100%)
// =================================================================================================
// - Mechanics:
//     1. Initialize adjacent pointers i = 0 and j = i + 1, along with score = 0.
//     2. Walk both pointers together while j < s.length():
//        - Cast adjacent characters to their ASCII integer values: c1 = (int) s.charAt(i), c2 = (int) s.charAt(j).
//        - Accumulate Math.abs(c1 - c2) into score.
//        - Advance both pointers (i++, j++).
//     3. Return final score.
//
// Complexity:
//   - Time Complexity: O(N) — Single linear pass over string of length N.
//   - Space Complexity: O(1) Auxiliary Space — Purely primitive integer variables.
// =================================================================================================

public class LC3110_ScoreOfAString {

    // Approach 1: Adjacent Two-Pointer ASCII Difference (Krish's Accepted Solve - 1 ms Beats 100%)
    public int scoreOfString(String s) {
        int i = 0;
        int j = i + 1;
        int score = 0;
        while (i < s.length() - 1 && j < s.length()) {
            int c1 = (int) s.charAt(i);
            int c2 = (int) s.charAt(j);
            score += Math.abs(c1 - c2);
            i++;
            j++;
        }
        return score;
    }

    public static void main(String[] args) {
        LC3110_ScoreOfAString solver = new LC3110_ScoreOfAString();

        // Test 1: "hello" -> |104-101| + |101-108| + |108-108| + |108-111| = 3 + 7 + 0 + 3 = 13
        System.out.println("Test 1 (\"hello\"): " + solver.scoreOfString("hello") + " (Expected: 13)");

        // Test 2: "zaz" -> |122-97| + |97-122| = 25 + 25 = 50
        System.out.println("Test 2 (\"zaz\"): " + solver.scoreOfString("zaz") + " (Expected: 50)");
    }
}
