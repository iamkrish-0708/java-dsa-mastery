package gfg;

import java.util.ArrayDeque;
import java.util.Deque;

// GeeksforGeeks - Expression contains redundant bracket or not (Check Redundant Brackets)
// Difficulty: Medium
// Problem: Given a string of balanced expression str, find if it contains a redundant parenthesis
//          or not. A set of parenthesis are redundant if the same sub-expression is surrounded by
//          unnecessary or multiple brackets (e.g. ((a+b)) or (a)).
//
// =================================================================================================
// 💡 TECHNIQUE: OPERATOR + OPENING BRACKET STACK CHECK (KRISH'S ACCEPTED SOLVE)
// =================================================================================================
// - Mechanics:
//     1. Push opening brackets ('(', '{', '[') and operators ('+', '-', '*', '/') onto `st`.
//     2. On any closing bracket:
//        - If `st.peek()` is immediately an opening bracket, there was NO operator between them ->
//          redundant (`return true`).
//        - Otherwise, pop operators (`while (!st.isEmpty())`) until the matching opening bracket is
//          found and popped.
//     3. If the loop finishes without finding empty bracket pairs, return `false`.
//
// Complexity:
//   - Time Complexity: O(N) — Each character is pushed and popped at most once.
//   - Space Complexity: O(N) — Stack holds up to N brackets/operators.
// =================================================================================================

public class GFG_CheckRedundantBrackets {

    // Krish's Accepted Solve
    public boolean checkRedundancy(String s) {
        Deque<Character> st = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '[' || ch == '(' || ch == '{' || ch == '/' || ch == '+' || ch == '-' || ch == '*') {
                st.push(ch);
            } else if (ch == ']' || ch == ')' || ch == '}') {
                if (st.peek() == '[' || st.peek() == '(' || st.peek() == '{') {
                    return true;
                } else {
                    while (!st.isEmpty()) {
                        if (ch == ')' && st.peek() == '(') {
                            st.pop();
                            break;
                        }
                        if (ch == '}' && st.peek() == '{') {
                            st.pop();
                            break;
                        }
                        if (ch == ']' && st.peek() == '[') {
                            st.pop();
                            break;
                        }
                        st.pop();
                    }
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        GFG_CheckRedundantBrackets solver = new GFG_CheckRedundantBrackets();
        System.out.println("Test 1 (\"((a+b))\"): " + solver.checkRedundancy("((a+b))") + " (Expected: true)");
        System.out.println("Test 2 (\"(a+(b)/c)\"): " + solver.checkRedundancy("(a+(b)/c)") + " (Expected: true)");
        System.out.println("Test 3 (\"(a+b+(c+d))\"): " + solver.checkRedundancy("(a+b+(c+d))") + " (Expected: false)");
    }
}
