package gfg;

import java.util.ArrayDeque;
import java.util.Deque;

// GeeksforGeeks - Count the Reversals (Minimum Bracket Reversal - Lecture 111)
// Difficulty: Medium
// Problem: Given a string s consisting of only opening and closing curly brackets '{' and '}',
//          find out the minimum number of reversals required to convert the string into a
//          balanced expression. Return -1 if it cannot be balanced.
//
// =================================================================================================
// 💡 TECHNIQUE: CANCEL VALID PAIRS + CEIL(OPEN/2) + CEIL(CLOSE/2) (KRISH'S LECTURE 111 SOLVE)
// =================================================================================================
// - Mechanics & Formula Insight:
//     1. Odd length `(s.length() & 1) != 0` can never be balanced -> return -1 immediately.
//     2. Push unmatched brackets onto `st`; whenever `'}'` meets `'{'` at `st.peek()`, pop `'{'`
//        to cancel out valid `{}` pairs.
//     3. Remaining stack only has `close` `'}'`s followed by `open` `'{'`s (form `}}}...{{{`):
//        - `{{` or `}}` needs 1 reversal; `}{` needs 2 reversals.
//        - `(open + 1) / 2 + (close + 1) / 2` gives `ceil(open/2) + ceil(close/2)` for BOTH
//          even and odd counts via integer floor division!
//
// Complexity:
//   - Time Complexity: O(N) — Single pass to cancel + single pass to count remaining stack.
//   - Space Complexity: O(N) — Stack holds unmatched brackets (can also be O(1) with counters).
// =================================================================================================

public class GFG_CountTheReversals {

    // Krish's Accepted Solve
    public int countMinReversals(String s) {
        if ((s.length() & 1) != 0) {
            return -1;
        }
        Deque<Character> st = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch == '}' && !st.isEmpty() && st.peek() == '{') {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        int open = 0;
        int close = 0;
        while (!st.isEmpty()) {
            if (st.peek() == '{') {
                open++;
            } else {
                close++;
            }
            st.pop();
        }
        return (((open + 1) / 2) + ((close + 1) / 2));
    }

    public static void main(String[] args) {
        GFG_CountTheReversals solver = new GFG_CountTheReversals();
        System.out.println("Test 1 (\"}{{}}{{}{\"): " + solver.countMinReversals("}{{}}{{}") + " (Expected: 2)");
        System.out.println("Test 2 (\"{{}{{{}{{}}{{\"): " + solver.countMinReversals("{{}{{{}{{}}{{") + " (Expected: -1)");
        System.out.println("Test 3 (\"}{}{}\"): " + solver.countMinReversals("}{}{") + " (Expected: 2)");
    }
}
