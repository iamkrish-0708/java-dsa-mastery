package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode #921 - Minimum Add to Make Parentheses Valid
// Difficulty: Medium (Lecture 110)
// Problem: A parentheses string is valid if and only if every '(' has a matching ')'.
//          Given a parentheses string s, return the minimum number of parentheses we must add
//          to make the resulting string valid.
//
// =================================================================================================
// 💡 TECHNIQUE: ARRAYDEQUE UNMATCHED PARENTHESIS COUNT (KRISH'S INDEPENDENT SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Push `'('` onto `stack`.
//     2. On `')'`: if `stack.isEmpty()`, increment `count` (needs an opening `'('`); else `stack.pop()`.
//     3. Return `stack.size() + count` (unmatched `'('` remaining + unmatched `')'` seen).
//     (Note: Since `stack` only stores `'('`, replacing it with `int open = 0` gives O(1) space!)
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through s.
//   - Space Complexity: O(N) — Stack holds up to N '(' characters.
// =================================================================================================

public class LC921_MinimumAddToMakeParenthesesValid {

    // Krish's Independent Pre-Lecture Solve
    public int minAddToMakeValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                if (stack.isEmpty()) {
                    count++;
                } else {
                    stack.pop();
                }
            }
        }
        return (stack.isEmpty()) ? count : stack.size() + count;
    }

    public static void main(String[] args) {
        LC921_MinimumAddToMakeParenthesesValid solver = new LC921_MinimumAddToMakeParenthesesValid();
        System.out.println("Test 1 (\"())\"): " + solver.minAddToMakeValid("())") + " (Expected: 1)");
        System.out.println("Test 2 (\"(((\"): " + solver.minAddToMakeValid("(((") + " (Expected: 3)");
        System.out.println("Test 3 (\"()))((\"): " + solver.minAddToMakeValid("()))((") + " (Expected: 4)");
    }
}
