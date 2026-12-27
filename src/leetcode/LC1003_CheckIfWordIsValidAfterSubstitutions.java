package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode #1003 - Check If Word Is Valid After Substitutions
// Difficulty: Medium (Lecture 109)
// Problem: Given a string s, determine if it is valid. A string s is valid if, starting with
//          an empty string t = "", you can transform t into s after performing the following
//          operation any number of times: insert string "abc" into any position in t.
//
// =================================================================================================
// 💡 TECHNIQUE: ARRAYDEQUE 'a'-'b'-'c' CANCELLATION (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Push any character other than `'c'` (`'a'` or `'b'`) onto `stack`.
//     2. Whenever `'c'` is encountered:
//        - Require `stack.size() >= 2`.
//        - Pop and verify top is `'b'`, then pop and verify next is `'a'`; otherwise return false.
//     3. Return `stack.isEmpty()` at the end.
//
// Complexity:
//   - Time Complexity: O(N) — Each character is pushed and popped at most once.
//   - Space Complexity: O(N) — Stack holds unmatched characters.
// =================================================================================================

public class LC1003_CheckIfWordIsValidAfterSubstitutions {

    // Krish's Accepted Solve
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != 'c') {
                stack.push(ch);
            } else {
                if (stack.size() < 2) {
                    return false;
                }
                if (stack.peek() != 'b') {
                    return false;
                }
                stack.pop();
                if (stack.peek() != 'a') {
                    return false;
                }
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        LC1003_CheckIfWordIsValidAfterSubstitutions solver =
                new LC1003_CheckIfWordIsValidAfterSubstitutions();

        System.out.println("Test 1 (\"aabcbc\"): " + solver.isValid("aabcbc") + " (Expected: true)");
        System.out.println("Test 2 (\"abcabcababcc\"): " + solver.isValid("abcabcababcc") + " (Expected: true)");
        System.out.println("Test 3 (\"abccba\"): " + solver.isValid("abccba") + " (Expected: false)");
        System.out.println("Test 4 (\"cababc\"): " + solver.isValid("cababc") + " (Expected: false)");
    }
}
