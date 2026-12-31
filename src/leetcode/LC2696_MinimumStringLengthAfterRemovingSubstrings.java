package leetcode;

import java.util.ArrayDeque;

public class LC2696_MinimumStringLengthAfterRemovingSubstrings {

    public int minLength(String s) {
        ArrayDeque<Character> st = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (st.isEmpty()) {
                st.push(ch);
            } else if ((ch == 'B' && st.peek() == 'A') || (ch == 'D' && st.peek() == 'C')) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        return st.size();
    }

    public static void main(String[] args) {
        LC2696_MinimumStringLengthAfterRemovingSubstrings sol = new LC2696_MinimumStringLengthAfterRemovingSubstrings();
        String[] tests = {
            "ABFCACDB",
            "ACBBD",
            "ABCD",
            "CABD"
        };
        int[] expected = {2, 5, 0, 0};
        for (int i = 0; i < tests.length; i++) {
            int res = sol.minLength(tests[i]);
            System.out.println("Test " + (i + 1) + ": \"" + tests[i] + "\" -> " + res + " (Expected: " + expected[i] + ")");
        }
    }
}
