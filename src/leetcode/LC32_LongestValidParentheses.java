package leetcode;

import java.util.ArrayDeque;
import java.util.Deque;

// LeetCode #32 - Longest Valid Parentheses
// Difficulty: Hard (Lecture 112)
// Problem: Given a string containing just the characters '(' and ')', return the length of the
//          longest valid (well-formed) parentheses substring.
//
// =================================================================================================
// 💡 TECHNIQUE: INDEX STACK WITH -1 BOUNDARY MARKER (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Push `-1` onto `st` as the initial boundary marker before index 0.
//     2. On `'('`, push `index`.
//     3. On `')'`, pop the top element:
//        - If `!st.isEmpty()`, `st.peek()` is the index of the last unmatched bracket ->
//          `maxLen = Math.max(maxLen, index - st.peek())`.
//        - If `st.isEmpty()`, push `index` as the new boundary marker.
//
// Complexity:
//   - Time Complexity: O(N) — Each index is pushed and popped at most once.
//   - Space Complexity: O(N) — Stack holds indices.
// =================================================================================================

public class LC32_LongestValidParentheses {

    // Krish's Accepted Solve
    public int longestValidParentheses(String s) {
        Deque<Integer> st = new ArrayDeque<>(); // stack to save index
        int maxLen = 0; // store max valid substring length
        st.push(-1); // act as boundary marker for initial case
        int index = 0;
        while (index < s.length()) {
            char ch = s.charAt(index);
            // push index when open bracket
            if (ch == '(') {
                st.push(index);
            }
            // close bracket case
            else {
                st.pop();
                // if stack is not empty after pop than update the maxLen
                if (!st.isEmpty()) {
                    int i = st.peek();
                    maxLen = Math.max(maxLen, index - i);
                }
                // if stack becomes empty add new boundary marker
                else {
                    st.push(index);
                }
            }
            index++;
        }
        return maxLen;
    }

    public static void main(String[] args) {
        LC32_LongestValidParentheses solver = new LC32_LongestValidParentheses();
        System.out.println("Test 1 (\"(()\"): " + solver.longestValidParentheses("(()") + " (Expected: 2)");
        System.out.println("Test 2 (\")()())\"): " + solver.longestValidParentheses(")()())") + " (Expected: 4)");
        System.out.println("Test 3 (\"()(()\"): " + solver.longestValidParentheses("()(()") + " (Expected: 2)");
        System.out.println("Test 4 (\"\"): " + solver.longestValidParentheses("") + " (Expected: 0)");
    }
}
