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
// 💡 TECHNIQUE: O(1) SPACE OPEN/CLOSE COUNTERS & STACK CANCELLATION (KRISH'S SOLVES)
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
//   - Approach 1 (O(1) Space Counters): Time O(N), Space O(1) Auxiliary Space.
//   - Approach 2 (ArrayDeque Stack): Time O(N), Space O(N).
// =================================================================================================

public class GFG_CountTheReversals {

    // Approach 1: Optimal O(1) Space Open/Close Counters (Krish's Accepted Solve)
    public int countMinReversals(String s) {
        if ((s.length() & 1) != 0) {
            return -1;
        }
        int open = 0;
        int close = 0;
        for (char ch : s.toCharArray()) {
            if (ch == '}' && open > 0) {
                open--;
            } else {
                if (ch == '{') {
                    open++;
                } else if (ch == '}') {
                    close++;
                }
            }
        }
        return (((open + 1) / 2) + ((close + 1) / 2));
    }

    // Approach 2: ArrayDeque Stack Cancellation (Krish's Lecture 111 Solve)
    public int countMinReversalsStack(String s) {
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
