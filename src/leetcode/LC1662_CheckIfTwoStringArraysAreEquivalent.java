package leetcode;

// LeetCode #1662 - Check If Two String Arrays are Equivalent
// Difficulty: Easy
// Problem: Given two string arrays word1 and word2, return true if the two arrays represent
//          the same string, and false otherwise.
//          A string is represented by an array if the array elements concatenated in order forms the string.
//
// =================================================================================================
// 💡 TECHNIQUE: STRINGBUILDER CONCATENATION & VALUE EQUALITY (KRISH'S 150TH SOLVE - 1 ms ⚡)
// =================================================================================================
// - Mechanics & Java Insight:
//     1. Build concatenated strings using StringBuilder sb1 and sb2.
//     2. Crucial Java Gotcha:
//        StringBuilder does NOT override Object.equals(), so sb1.equals(sb2) compares memory
//        references instead of characters!
//        Always convert to String first: sb1.toString().equals(sb2.toString()).
//
// Complexity:
//   - Time Complexity: O(N + M) — Total characters across word1 and word2.
//   - Space Complexity: O(N + M) Auxiliary Space for StringBuilder buffers.
// =================================================================================================

public class LC1662_CheckIfTwoStringArraysAreEquivalent {

    // Approach 1: StringBuilder Concatenation + .toString().equals() (Krish's 150th Solve - 1 ms)
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (String w : word1) {
            sb1.append(w);
        }
        for (String w : word2) {
            sb2.append(w);
        }
        return sb1.toString().equals(sb2.toString());
    }

    public static void main(String[] args) {
        LC1662_CheckIfTwoStringArraysAreEquivalent solver = new LC1662_CheckIfTwoStringArraysAreEquivalent();

        // Test 1: ["ab", "c"] vs ["a", "bc"] -> true
        System.out.println("Test 1: " + solver.arrayStringsAreEqual(new String[]{"ab", "c"}, new String[]{"a", "bc"}) + " (Expected: true)");

        // Test 2: ["a", "cb"] vs ["ab", "c"] -> false
        System.out.println("Test 2: " + solver.arrayStringsAreEqual(new String[]{"a", "cb"}, new String[]{"ab", "c"}) + " (Expected: false)");

        // Test 3: ["abc", "d", "defg"] vs ["abcddefg"] -> true
        System.out.println("Test 3: " + solver.arrayStringsAreEqual(new String[]{"abc", "d", "defg"}, new String[]{"abcddefg"}) + " (Expected: true)");
    }
}
