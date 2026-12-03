package leetcode;

import java.util.ArrayList;
import java.util.List;

// LeetCode #2942 - Find Words Containing Character
// Difficulty: Easy
// Problem: You are given a 0-indexed array of strings words and a character x.
//          Return an array of indices representing the words that contain the character x.
//          Note that the returned array may be in any order.
//
// =================================================================================================
// 💡 TECHNIQUE: EARLY-EXIT CHARACTER SCAN (KRISH'S SOLVE - 2 ms ⚡ BEATS 91%)
// =================================================================================================
// - Mechanics:
//     1. Initialize result list ans.
//     2. Outer loop iterates through each word index i from 0 to words.length - 1.
//     3. Inner loop scans characters of words[i]:
//        - As soon as ch == x is found, append index i to ans and immediately break!
//        - Early break prevents duplicate index additions and skips scanning remaining characters.
//
// - Alternative (String.indexOf):
//     if (words[i].indexOf(x) != -1) ans.add(i); — uses JVM intrinsic character search.
//
// Complexity:
//   - Time Complexity: O(N * L) worst case, where N is number of words and L is average word length.
//   - Space Complexity: O(1) Auxiliary Space (excluding the output List<Integer>).
// =================================================================================================

public class LC2942_FindWordsContainingCharacter {

    // Approach 1: Manual Character Scan with Early Break (Krish's Accepted Solve - 2 ms Beats 91%)
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            for (int j = 0; j < word.length(); j++) {
                char ch = word.charAt(j);
                if (ch == x) {
                    ans.add(i);
                    break;
                }
            }
        }
        return ans;
    }

    // Approach 2: Built-in indexOf Intrinsic (1 ms)
    public List<Integer> findWordsContainingIndexOf(String[] words, char x) {
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(x) != -1) {
                ans.add(i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        LC2942_FindWordsContainingCharacter solver = new LC2942_FindWordsContainingCharacter();

        // Test 1: ["leet", "code"], x = 'e' -> [0, 1]
        String[] test1 = {"leet", "code"};
        System.out.println("Test 1: " + solver.findWordsContaining(test1, 'e') + " (Expected: [0, 1])");

        // Test 2: ["abc", "bcd", "aaaa", "cbc"], x = 'a' -> [0, 2]
        String[] test2 = {"abc", "bcd", "aaaa", "cbc"};
        System.out.println("Test 2: " + solver.findWordsContaining(test2, 'a') + " (Expected: [0, 2])");

        // Test 3: ["abc", "bcd", "aaaa", "cbc"], x = 'z' -> []
        System.out.println("Test 3: " + solver.findWordsContaining(test2, 'z') + " (Expected: [])");
    }
}
