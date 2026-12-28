package leetcode;

import java.util.HashSet;
import java.util.Set;

// LeetCode #1832 - Check if the Sentence Is Pangram
// Difficulty: Easy
// Problem: A pangram is a sentence where every letter of the English alphabet appears at least once.
//          Given a string sentence containing only lowercase English letters, return true if
//          sentence is a pangram, or false otherwise.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHSET DISTINCT LETTER COUNT (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Early length check: if `sentence.length() < 26`, impossible -> return false.
//     2. Add every character to `Set<Character> seen`.
//     3. Return `seen.size() == 26`.
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through sentence.
//   - Space Complexity: O(1) — Set holds at most 26 lowercase English letters.
// =================================================================================================

public class LC1832_CheckIfTheSentenceIsPangram {

    // Krish's Accepted Solve
    public boolean checkIfPangram(String sentence) {
        if (sentence.length() < 26) {
            return false;
        }
        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < sentence.length(); i++) {
            seen.add(sentence.charAt(i));
        }
        return (seen.size() == 26);
    }

    public static void main(String[] args) {
        LC1832_CheckIfTheSentenceIsPangram solver = new LC1832_CheckIfTheSentenceIsPangram();
        System.out.println("Test 1 (pangram): " + solver.checkIfPangram("thequickbrownfoxjumpsoverthelazydog") + " (Expected: true)");
        System.out.println("Test 2 (\"leetcode\"): " + solver.checkIfPangram("leetcode") + " (Expected: false)");
    }
}
