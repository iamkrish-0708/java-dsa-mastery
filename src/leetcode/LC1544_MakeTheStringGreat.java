package leetcode;

import java.util.ArrayDeque;

public class LC1544_MakeTheStringGreat {

    public String makeGood(String s) {
        ArrayDeque<Character> st = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (!st.isEmpty() && (Math.abs(st.peek() - ch) == 32)) {
                st.pop();
            } else {
                st.push(ch);
            }
        }
        StringBuilder ans = new StringBuilder();
        while (!st.isEmpty()) {
            ans.append(st.pollLast());
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        LC1544_MakeTheStringGreat sol = new LC1544_MakeTheStringGreat();
        String[] tests = {
            "leEeetcode",
            "abBAcC",
            "s",
            "Pp",
            "aa"
        };
        String[] expected = {
            "leetcode",
            "",
            "s",
            "",
            "aa"
        };
        for (int i = 0; i < tests.length; i++) {
            String res = sol.makeGood(tests[i]);
            System.out.println("Test " + (i + 1) + ": \"" + tests[i] + "\" -> \"" + res + "\" (Expected: \"" + expected[i] + "\")");
        }
    }
}
