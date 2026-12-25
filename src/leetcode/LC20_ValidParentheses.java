package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode #20 - Valid Parentheses
// Difficulty: Easy (Blind 75 / Top Interview 150)
// Problem: Given a string s containing just the characters '(', ')', '{', '}', '[' and ']',
//          determine if the input string is valid.
//
// =================================================================================================
// 💡 TECHNIQUE: ARRAYDEQUE BRACKET MATCHING (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Push opening brackets '(', '{', '[' onto `Deque<Character> st = new ArrayDeque<>()`.
//     2. On any closing bracket:
//        - If `st.isEmpty()`, there is no matching opening bracket -> return false.
//        - Verify `st.peek()` matches the closing bracket type; if not -> return false.
//        - Pop the matched opening bracket.
//     3. Return `st.isEmpty()` (ensures no unmatched opening brackets remain).
//
// Complexity:
//   - Time Complexity: O(N) — Single pass through string s.
//   - Space Complexity: O(N) — Stack holds up to N opening brackets.
// =================================================================================================

public class LC20_ValidParentheses {

    // Krish's Accepted Solve
    public boolean isValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
                    return false;
                }
                if (ch == ')' && st.peek() != '(') {
                    return false;
                }
                if (ch == ']' && st.peek() != '[') {
                    return false;
                }
                if (ch == '}' && st.peek() != '{') {
                    return false;
                }
                st.pop();
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        LC20_ValidParentheses solver = new LC20_ValidParentheses();
        System.out.println("Test 1 (\"()\"): " + solver.isValid("()") + " (Expected: true)");
        System.out.println("Test 2 (\"()[]{}\"): " + solver.isValid("()[]{}") + " (Expected: true)");
        System.out.println("Test 3 (\"(]\"): " + solver.isValid("(]") + " (Expected: false)");
        System.out.println("Test 4 (\"([])\"): " + solver.isValid("([])") + " (Expected: true)");
        System.out.println("Test 5 (\"]\"): " + solver.isValid("]") + " (Expected: false)");
    }
}
