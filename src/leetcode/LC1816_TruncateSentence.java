package leetcode;

// LeetCode #1816 - Truncate Sentence
// Difficulty: Easy
// Problem: A sentence is a list of words that are separated by a single space with no leading
//          or trailing spaces. Given a sentence s and an integer k, truncate s such that it
//          contains only the first k words. Return s after truncating it.
//
// =================================================================================================
// 💡 TECHNIQUE: SPACE-COUNT + DIRECT SUBSTRING (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Scan characters left to right, counting spaces (`ch == ' '`).
//     2. As soon as `count == k` (the k-th space is reached), return `s.substring(0, i)` directly
//        (avoids allocating a `String[]` via `s.split(" ")`).
//     3. If fewer than `k` spaces exist (sentence has exactly `k` words), return `s`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass up to the k-th space.
//   - Space Complexity: O(1) Auxiliary Space (excluding output substring).
// =================================================================================================

public class LC1816_TruncateSentence {

    // Krish's Accepted Solve
    public String truncateSentence(String s, int k) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == ' ') {
                count++;
            }
            if (count == k) {
                return s.substring(0, i);
            }
        }
        return s;
    }

    public static void main(String[] args) {
        LC1816_TruncateSentence solver = new LC1816_TruncateSentence();
        System.out.println("Test 1: \"" + solver.truncateSentence("Hello how are you Contestant", 4) + "\" (Expected: \"Hello how are you\")");
        System.out.println("Test 2: \"" + solver.truncateSentence("What is the solution to this problem", 4) + "\" (Expected: \"What is the solution\")");
        System.out.println("Test 3: \"" + solver.truncateSentence("chopper is not a tanuki", 5) + "\" (Expected: \"chopper is not a tanuki\")");
    }
}
