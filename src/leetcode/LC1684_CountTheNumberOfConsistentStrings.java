package leetcode;

import java.util.HashSet;
import java.util.Set;

// LeetCode #1684 - Count the Number of Consistent Strings
// Difficulty: Easy
// Problem: You are given a string allowed consisting of distinct characters and an array of
//          strings words. A string is consistent if all characters in the string appear in the
//          string allowed. Return the number of consistent strings in the array words.
//
// =================================================================================================
// 💡 TECHNIQUE: HASHSET<CHARACTER> ALLOWED-SET + EARLY BREAK (KRISH'S SOLVE - 12 ms)
// =================================================================================================
// - Mechanics:
//     1. Store all characters of `allowed` in `Set<Character> pass` for O(1) lookup.
//     2. For each `word`, scan its characters; if `!pass.contains(ch)`, set `count = 0` and break.
//        Otherwise keep `count = 1` and add to `ans`.
//
// Complexity:
//   - Time Complexity: O(A + W) — Linear in allowed length A plus total characters W across words.
//   - Space Complexity: O(1) — Set holds at most 26 lowercase English letters.
// =================================================================================================

public class LC1684_CountTheNumberOfConsistentStrings {

    // Krish's Accepted Solve (12 ms)
    public int countConsistentStrings(String allowed, String[] words) {
        Set<Character> pass = new HashSet<>();
        for (int i = 0; i < allowed.length(); i++) {
            pass.add(allowed.charAt(i));
        }
        int ans = 0;
        for (String word : words) {
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (!pass.contains(ch)) {
                    count = 0;
                    break;
                } else {
                    count = 1;
                }
            }
            ans += count;
        }
        return ans;
    }

    public static void main(String[] args) {
        LC1684_CountTheNumberOfConsistentStrings solver =
                new LC1684_CountTheNumberOfConsistentStrings();

        System.out.println("Test 1: " + solver.countConsistentStrings(
                "ab", new String[]{"ad", "bd", "aaab", "baa", "badab"}) + " (Expected: 2)");
        System.out.println("Test 2: " + solver.countConsistentStrings(
                "abc", new String[]{"a", "b", "c", "ab", "ac", "bc", "abc"}) + " (Expected: 7)");
        System.out.println("Test 3: " + solver.countConsistentStrings(
                "cad", new String[]{"cc", "acd", "b", "ba", "bac", "bad", "ac", "d"}) + " (Expected: 4)");
    }
}
