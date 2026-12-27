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
// 💡 TECHNIQUE: O(1) SPACE OPEN/CLOSE COUNTERS (0 ms ⚡) & ARRAYDEQUE STACK (KRISH'S SOLVES)
// =================================================================================================
// - Mechanics:
//     1. Push `'('` onto `stack`.
//     2. On `')'`: if `stack.isEmpty()`, increment `count` (needs an opening `'('`); else `stack.pop()`.
//     3. Return `stack.size() + count` (unmatched `'('` remaining + unmatched `')'` seen).
//     (Note: Since `stack` only stores `'('`, replacing it with `int open = 0` gives O(1) space!)
//
// Complexity:
//   - Approach 1 (O(1) Space Counters): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (ArrayDeque Stack): Time O(N), Space O(N).
// =================================================================================================

public class LC921_MinimumAddToMakeParenthesesValid {

    // Approach 1: Optimal O(1) Space Open/Close Counters (Krish's Accepted Solve - 0 ms Beats 100%)
    public int minAddToMakeValid(String s) {
        int openings = 0;
        int closings = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '(') {
                openings++;
            } else if (ch == ')') {
                if (openings == 0) {
                    closings++;
                } else {
                    openings--;
                }
            }
        }
        return openings + closings;
    }

    // Approach 2: ArrayDeque Stack Simulation (Krish's Initial Independent Solve)
    public int minAddToMakeValidStack(String s) {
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
